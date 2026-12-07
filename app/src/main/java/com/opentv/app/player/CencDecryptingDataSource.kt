package com.opentv.app.player

import android.net.Uri
import android.util.LruCache
import androidx.annotation.OptIn
import androidx.media3.common.C
import androidx.media3.common.util.UnstableApi
import androidx.media3.datasource.BaseDataSource
import androidx.media3.datasource.DataSource
import androidx.media3.datasource.DataSpec
import java.io.ByteArrayOutputStream
import java.io.IOException
import kotlin.math.min

/**
 * Media3 [DataSource] that transparently decrypts non-fragmented CENC (`cenc-aes-ctr`)
 * MP4 streams on the fly using HTTP Range requests to parse `moov` and decrypt sample payloads.
 */
@OptIn(UnstableApi::class)
class CencDecryptingDataSource(
    private val upstream: DataSource,
    private val contentKeyHex: String
) : BaseDataSource(/* isNetwork = */ true) {

    private var activeDataSpec: DataSpec? = null
    private var currentUri: Uri? = null
    private var layout: CencLayout? = null
    private var filePosition: Long = 0L
    private var opened: Boolean = false

    override fun open(dataSpec: DataSpec): Long {
        transferInitializing(dataSpec)
        val uri = dataSpec.uri
        currentUri = uri
        val resolvedLayout = getOrLoadLayout(uri, dataSpec.httpRequestHeaders)
        layout = resolvedLayout
        val length = upstream.open(dataSpec)
        filePosition = dataSpec.position
        activeDataSpec = dataSpec
        opened = true
        transferStarted(dataSpec)
        return length
    }

    override fun read(buffer: ByteArray, offset: Int, length: Int): Int {
        if (length == 0) return 0
        val bytesRead = upstream.read(buffer, offset, length)
        if (bytesRead == C.RESULT_END_OF_INPUT) {
            return C.RESULT_END_OF_INPUT
        }
        if (bytesRead > 0) {
            layout?.apply(filePosition, buffer, offset, bytesRead)
            filePosition += bytesRead
            bytesTransferred(bytesRead)
        }
        return bytesRead
    }

    override fun getUri(): Uri? = upstream.uri ?: currentUri

    override fun getResponseHeaders(): Map<String, List<String>> = upstream.responseHeaders

    override fun close() {
        currentUri = null
        activeDataSpec = null
        if (opened) {
            opened = false
            try {
                upstream.close()
            } finally {
                transferEnded()
            }
        }
    }

    private fun getOrLoadLayout(uri: Uri, headers: Map<String, String>): CencLayout {
        val cacheKey = "${uri}|$contentKeyHex"
        layoutCache.get(cacheKey)?.let { return it }

        val keyBytes = try {
            CencLayout.decodeHexKey(contentKeyHex)
        } catch (e: Mp4StructureException) {
            throw IOException(e.message, e)
        }

        val parsed = try {
            loadCencLayout(uri, headers, keyBytes)
        } catch (e: Mp4StructureException) {
            throw IOException(e.message, e)
        }
        layoutCache.put(cacheKey, parsed)
        return parsed
    }

    private fun loadCencLayout(
        uri: Uri,
        headers: Map<String, String>,
        keyBytes: ByteArray
    ): CencLayout {
        val first = fetchRange(uri, headers, 0L, WINDOW_SIZE - 1L)
        var data = first.bytes
        val total = first.total
        var position = 0L
        var origin = 0L

        for (i in 0 until MAX_TOP_BOXES) {
            if (position + 16L > origin + data.size) {
                if (position + 16L > total) break
                origin = position
                val endInclusive = min(origin + WINDOW_SIZE, total) - 1L
                data = fetchRange(uri, headers, origin, endInclusive).bytes
            }
            if (position + 16L > origin + data.size) break
            val localOffset = (position - origin).toInt()
            var size = CencLayout.u32(data, localOffset)
            if (size == 1L) {
                size = CencLayout.u64(data, localOffset + 8)
            } else if (size == 0L) {
                size = total - position
            }
            if (size < 8L || size > total - position) break
            val type = CencLayout.fourcc(data, localOffset + 4)
            if (type != "moov") {
                position += size
                continue
            }
            if (size > MOOV_LIMIT) break
            if (position + size > origin + data.size) {
                origin = position
                data = fetchRange(uri, headers, position, position + size - 1L).bytes
            }
            if (position + size > origin + data.size) break
            val moovStart = (position - origin).toInt()
            val moovBytes = data.copyOfRange(moovStart, moovStart + size.toInt())
            return CencLayout.parse(moovBytes, position, total, keyBytes)
        }
        throw Mp4StructureException("没有在视频里找到可解析的索引信息")
    }

    private data class RangeChunk(val bytes: ByteArray, val total: Long)

    private fun fetchRange(
        uri: Uri,
        headers: Map<String, String>,
        start: Long,
        endInclusive: Long
    ): RangeChunk {
        val length = (endInclusive - start + 1L).coerceAtLeast(1L)
        val spec = DataSpec.Builder()
            .setUri(uri)
            .setPosition(start)
            .setLength(length)
            .setHttpRequestHeaders(headers)
            .build()
        val openedLen = upstream.open(spec)
        try {
            val total = parseContentRangeTotal(upstream.responseHeaders)
                ?: if (start == 0L && openedLen != C.LENGTH_UNSET.toLong()) openedLen else -1L
            val out = ByteArrayOutputStream()
            val buf = ByteArray(16 * 1024)
            while (true) {
                val read = upstream.read(buf, 0, buf.size)
                if (read == C.RESULT_END_OF_INPUT || read <= 0) break
                out.write(buf, 0, read)
            }
            val bytes = out.toByteArray()
            val resolvedTotal = if (total > 0L) total else start + bytes.size
            return RangeChunk(bytes, resolvedTotal)
        } finally {
            runCatching { upstream.close() }
        }
    }

    private fun parseContentRangeTotal(headers: Map<String, List<String>>): Long? {
        val cr = headers.entries.firstOrNull { it.key.equals("Content-Range", ignoreCase = true) }
            ?.value?.firstOrNull() ?: return null
        val slashIdx = cr.lastIndexOf('/')
        if (slashIdx < 0) return null
        return cr.substring(slashIdx + 1).trim().toLongOrNull()
    }

    class Factory(
        private val upstreamFactory: DataSource.Factory,
        private val contentKeyHex: String
    ) : DataSource.Factory {
        override fun createDataSource(): DataSource =
            CencDecryptingDataSource(upstreamFactory.createDataSource(), contentKeyHex)
    }

    companion object {
        private const val WINDOW_SIZE = 1L shl 20
        private const val MOOV_LIMIT = 64L shl 20
        private const val MAX_TOP_BOXES = 64
        private val layoutCache = LruCache<String, CencLayout>(12)
    }
}
