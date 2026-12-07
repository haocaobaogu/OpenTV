package com.opentv.app.player

import java.nio.charset.StandardCharsets
import javax.crypto.Cipher
import javax.crypto.spec.SecretKeySpec
import kotlin.math.max
import kotlin.math.min

class Mp4StructureException(message: String = "加密视频的文件结构无法识别") : Exception(message)

internal data class Mp4Box(
    val type: String,
    val start: Int,
    val body: Int,
    val end: Int
)

internal data class Mp4Table(
    val rowsOffset: Int,
    val rowsEnd: Int,
    val count: Int
)

internal class CencSample(
    val offset: Long,
    val size: Int,
    val iv: ByteArray,
    var spans: IntArray = intArrayOf(0, size)
)

internal class Aes128CtrCipher(key: ByteArray) {
    private val keySpec: SecretKeySpec
    private val localCipher = ThreadLocal.withInitial {
        Cipher.getInstance("AES/ECB/NoPadding")
    }

    init {
        require(key.size == 16) { "AES-128 key must be 16 bytes" }
        keySpec = SecretKeySpec(key, "AES")
    }

    fun xor(
        data: ByteArray,
        iv: ByteArray,
        start: Int = 0,
        end: Int = data.size,
        keystreamOffset: Int = 0
    ) {
        require(iv.size == 16) { "CTR IV must be 16 bytes" }
        val cipher = localCipher.get()!!
        cipher.init(Cipher.ENCRYPT_MODE, keySpec)
        val counter = ByteArray(16)
        val keystream = ByteArray(16)
        var position = keystreamOffset
        var offset = start
        while (offset < end) {
            System.arraycopy(iv, 0, counter, 0, 16)
            addCounter(counter, (position ushr 4).toLong())
            cipher.doFinal(counter, 0, 16, keystream, 0)
            var skip = position and 15
            while (skip < 16 && offset < end) {
                data[offset] = (data[offset].toInt() xor keystream[skip].toInt()).toByte()
                skip++
                offset++
            }
            position = (position and 15.inv()) + 16
        }
    }

    private fun addCounter(counter: ByteArray, blocks: Long) {
        var carry = blocks
        var i = 15
        while (i >= 0 && carry != 0L) {
            val sum = (counter[i].toInt() and 0xFF) + (carry and 0xFFL)
            counter[i] = (sum and 0xFFL).toByte()
            carry = (carry ushr 8) + (sum ushr 8)
            i--
        }
    }
}

class CencLayout private constructor(
    private val ctr: Aes128CtrCipher,
    val start: Long,
    val moov: ByteArray,
    val total: Long,
    private val samples: List<CencSample>
) {
    /**
     * Decrypts [data] in-place for bytes [bufOffset, bufOffset + length) corresponding to
     * file offset [fileOffset]. Replaces any overlap with `moov` and XOR-decrypts CENC samples.
     */
    fun apply(fileOffset: Long, data: ByteArray, bufOffset: Int, length: Int) {
        if (length <= 0) return
        val end = fileOffset + length
        val moovEnd = start + moov.size
        val overlapStart = max(fileOffset, start)
        val overlapEnd = min(end, moovEnd)
        if (overlapStart < overlapEnd) {
            val count = (overlapEnd - overlapStart).toInt()
            val srcPos = (overlapStart - start).toInt()
            val dstPos = bufOffset + (overlapStart - fileOffset).toInt()
            System.arraycopy(moov, srcPos, data, dstPos, count)
        }
        var idx = firstSample(fileOffset)
        while (idx < samples.size && samples[idx].offset < end) {
            applySample(samples[idx], fileOffset, end, data, bufOffset)
            idx++
        }
    }

    private fun firstSample(offset: Long): Int {
        var low = 0
        var high = samples.size
        while (low < high) {
            val mid = (low + high) ushr 1
            val s = samples[mid]
            if (s.offset + s.size > offset) {
                high = mid
            } else {
                low = mid + 1
            }
        }
        return low
    }

    private fun applySample(
        sample: CencSample,
        fileStart: Long,
        fileEnd: Long,
        data: ByteArray,
        bufOffset: Int
    ) {
        var position = sample.offset
        var protectedBytes = 0
        val spans = sample.spans
        var i = 0
        while (i + 1 < spans.size) {
            position += spans[i]
            val encLen = spans[i + 1]
            val low = max(position, fileStart)
            val high = min(position + encLen, fileEnd)
            if (low < high) {
                ctr.xor(
                    data = data,
                    iv = sample.iv,
                    start = bufOffset + (low - fileStart).toInt(),
                    end = bufOffset + (high - fileStart).toInt(),
                    keystreamOffset = protectedBytes + (low - position).toInt()
                )
            }
            position += encLen
            protectedBytes += encLen
            i += 2
        }
    }

    companion object {
        fun decodeHexKey(hex: String): ByteArray {
            val clean = hex.trim()
            if (clean.length != 32) {
                throw Mp4StructureException("视频解密密钥无效")
            }
            return ByteArray(16) { idx ->
                val hi = Character.digit(clean[idx * 2], 16)
                val lo = Character.digit(clean[idx * 2 + 1], 16)
                if (hi < 0 || lo < 0) throw Mp4StructureException("视频解密密钥无效")
                ((hi shl 4) or lo).toByte()
            }
        }

        fun parse(moovRaw: ByteArray, start: Long, total: Long, key: ByteArray): CencLayout {
            if (key.size != 16) throw Mp4StructureException("视频解密密钥无效")
            val moov = moovRaw.copyOf()
            val top = mp4Boxes(moov, 0, moov.size)
            if (top.size != 1 || top[0].type != "moov") {
                throw Mp4StructureException()
            }
            val samples = mutableListOf<CencSample>()
            for (track in mp4Boxes(moov, top[0].body, top[0].end)) {
                if (track.type == "trak") {
                    samples.addAll(trackSamples(moov, track))
                }
            }
            samples.sortBy { it.offset }
            return CencLayout(
                ctr = Aes128CtrCipher(key),
                start = start,
                moov = moov,
                total = total,
                samples = samples
            )
        }

        private fun trackSamples(moov: ByteArray, track: Mp4Box): List<CencSample> {
            var cursor: Mp4Box = track
            for (type in arrayOf("mdia", "minf", "stbl")) {
                cursor = mp4Child(moov, cursor, type) ?: throw Mp4StructureException()
            }
            val table = cursor
            val stsd = mp4Child(moov, table, "stsd") ?: throw Mp4StructureException()
            if (stsd.end - stsd.body < 8) throw Mp4StructureException()
            val entries = mp4Boxes(moov, stsd.body + 8, stsd.end)
            if (entries.isEmpty()) throw Mp4StructureException()
            val entry = entries[0]
            val fixed = when (entry.type) {
                "encv" -> 78
                "enca" -> 28
                else -> return emptyList()
            }
            if (entries.size != 1 || entry.end - entry.body < fixed) {
                throw Mp4StructureException()
            }
            val (original, ivSize) = protection(moov, entry, entry.body + fixed)
            val samples = readCencSamples(moov, table, ivSize)
            stripEncryption(moov, entry, entry.body + fixed, table, original)
            return samples
        }

        private fun protection(moov: ByteArray, entry: Mp4Box, from: Int): Pair<ByteArray, Int> {
            val scope = Mp4Box("", from - 8, from, entry.end)
            val sinf = mp4Child(moov, scope, "sinf") ?: throw Mp4StructureException()
            val frma = mp4Child(moov, sinf, "frma") ?: throw Mp4StructureException()
            val schm = mp4Child(moov, sinf, "schm") ?: throw Mp4StructureException()
            val schi = mp4Child(moov, sinf, "schi") ?: throw Mp4StructureException()
            if (frma.end - frma.body < 4 || schm.end - schm.body < 8) {
                throw Mp4StructureException()
            }
            val scheme = fourcc(moov, schm.body + 4)
            if (scheme != "cenc") {
                throw Mp4StructureException("视频用了暂不支持的加密方式 $scheme")
            }
            val tenc = mp4Child(moov, schi, "tenc") ?: throw Mp4StructureException()
            if (tenc.end - tenc.body < 24) throw Mp4StructureException()
            val ivSize = moov[tenc.body + 7].toInt() and 0xFF
            if (ivSize != 8 && ivSize != 16) throw Mp4StructureException()
            val original = moov.copyOfRange(frma.body, frma.body + 4)
            return original to ivSize
        }

        private fun stripEncryption(
            moov: ByteArray,
            entry: Mp4Box,
            from: Int,
            table: Mp4Box,
            original: ByteArray
        ) {
            System.arraycopy(original, 0, moov, entry.start + 4, 4)
            for (box in mp4Boxes(moov, table.body, table.end)) {
                if (box.type == "senc" || box.type == "saiz" || box.type == "saio") {
                    blankType(moov, box.start + 4)
                }
            }
            val top = mp4Boxes(moov, 0, moov.size)[0]
            for (box in mp4Boxes(moov, top.body, top.end)) {
                if (box.type == "pssh") {
                    blankType(moov, box.start + 4)
                }
            }
            for (box in mp4Boxes(moov, from, entry.end)) {
                if (box.type == "sinf") {
                    blankType(moov, box.start + 4)
                }
            }
        }

        private fun readCencSamples(moov: ByteArray, stbl: Mp4Box, ivSize: Int): List<CencSample> {
            val sizes = mp4Require(moov, stbl, "stsz")
            val runs = mp4Table(moov, mp4Require(moov, stbl, "stsc"), 4, 12)
            val senc = mp4Require(moov, stbl, "senc")
            val offsetsBox = mp4Child(moov, stbl, "co64")
                ?: mp4Child(moov, stbl, "stco")
                ?: throw Mp4StructureException()
            val isCo64 = offsetsBox.type == "co64"
            val offsets = mp4Table(moov, offsetsBox, 4, if (isCo64) 8 else 4)

            if (sizes.end - sizes.body < 12 || senc.end - senc.body < 8) {
                throw Mp4StructureException()
            }
            val subsamples = (moov[senc.body + 3].toInt() and 2) != 0
            val uniform = u32(moov, sizes.body + 4)
            val sizeTable = mp4Table(moov, sizes, 8, 0)
            val count = sizeTable.count
            if (uniform == 0L && count > (sizeTable.rowsEnd - sizeTable.rowsOffset) / 4) {
                throw Mp4StructureException()
            }
            val auxiliary = mp4Table(moov, senc, 4, 0)
            if (auxiliary.count != count) {
                throw Mp4StructureException()
            }

            var auxCursor = auxiliary.rowsOffset
            val auxEnd = auxiliary.rowsEnd

            fun takeBytes(bytes: Int): Int {
                if (auxCursor + bytes > auxEnd) throw Mp4StructureException()
                val pos = auxCursor
                auxCursor += bytes
                return pos
            }

            val samples = ArrayList<CencSample>(count)
            var run = 0
            for (chunk in 0 until offsets.count) {
                if (samples.size >= count) break
                if (runs.count == 0) throw Mp4StructureException()
                while (run + 1 < runs.count &&
                    u32(moov, runs.rowsOffset + (run + 1) * 12) <= (chunk + 1).toLong()
                ) {
                    run++
                }
                var offset = if (isCo64) {
                    u64(moov, offsets.rowsOffset + chunk * 8)
                } else {
                    u32(moov, offsets.rowsOffset + chunk * 4)
                }
                val perChunk = u32(moov, runs.rowsOffset + run * 12 + 4).toInt()
                for (i in 0 until perChunk) {
                    if (samples.size >= count) break
                    val sampleIdx = samples.size
                    val size = if (uniform != 0L) {
                        uniform.toInt()
                    } else {
                        u32(moov, sizeTable.rowsOffset + sampleIdx * 4).toInt()
                    }
                    val ivPos = takeBytes(ivSize)
                    val counter = ByteArray(16)
                    System.arraycopy(moov, ivPos, counter, 0, ivSize)
                    val spans = if (subsamples) {
                        val nPos = takeBytes(2)
                        val n = u16(moov, nPos)
                        val rowsPos = takeBytes(n * 6)
                        IntArray(n * 2).also { arr ->
                            for (k in 0 until n) {
                                arr[k * 2] = u16(moov, rowsPos + k * 6)
                                arr[k * 2 + 1] = u32(moov, rowsPos + k * 6 + 2).toInt()
                            }
                        }
                    } else {
                        intArrayOf(0, size)
                    }
                    var spanSum = 0L
                    for (s in spans) spanSum += s.toLong()
                    if (spanSum > size.toLong()) {
                        throw Mp4StructureException("视频加密索引不一致")
                    }
                    samples.add(CencSample(offset, size, counter, spans))
                    offset += size.toLong()
                }
            }
            if (samples.size != count) {
                throw Mp4StructureException()
            }
            return samples
        }

        private val FREE_BYTES = "free".toByteArray(StandardCharsets.US_ASCII)

        internal fun blankType(data: ByteArray, offset: Int) {
            System.arraycopy(FREE_BYTES, 0, data, offset, 4)
        }

        internal fun u16(data: ByteArray, offset: Int): Int =
            ((data[offset].toInt() and 0xFF) shl 8) or (data[offset + 1].toInt() and 0xFF)

        internal fun u32(data: ByteArray, offset: Int): Long =
            ((data[offset].toLong() and 0xFFL) shl 24) or
                ((data[offset + 1].toLong() and 0xFFL) shl 16) or
                ((data[offset + 2].toLong() and 0xFFL) shl 8) or
                (data[offset + 3].toLong() and 0xFFL)

        internal fun u64(data: ByteArray, offset: Int): Long =
            ((data[offset].toLong() and 0xFFL) shl 56) or
                ((data[offset + 1].toLong() and 0xFFL) shl 48) or
                ((data[offset + 2].toLong() and 0xFFL) shl 40) or
                ((data[offset + 3].toLong() and 0xFFL) shl 32) or
                ((data[offset + 4].toLong() and 0xFFL) shl 24) or
                ((data[offset + 5].toLong() and 0xFFL) shl 16) or
                ((data[offset + 6].toLong() and 0xFFL) shl 8) or
                (data[offset + 7].toLong() and 0xFFL)

        internal fun fourcc(data: ByteArray, offset: Int): String =
            String(data, offset, 4, StandardCharsets.US_ASCII)

        internal fun mp4Boxes(data: ByteArray, startPos: Int, endPos: Int): List<Mp4Box> {
            val boxes = mutableListOf<Mp4Box>()
            var pos = startPos
            while (pos < endPos) {
                if (endPos - pos < 8) throw Mp4StructureException()
                var size = u32(data, pos)
                var header = 8
                if (size == 1L) {
                    if (endPos - pos < 16) throw Mp4StructureException()
                    size = u64(data, pos + 8)
                    header = 16
                } else if (size == 0L) {
                    size = (endPos - pos).toLong()
                }
                if (size < header || size > (endPos - pos).toLong()) {
                    throw Mp4StructureException()
                }
                val boxSize = size.toInt()
                boxes.add(Mp4Box(fourcc(data, pos + 4), pos, pos + header, pos + boxSize))
                pos += boxSize
            }
            return boxes
        }

        internal fun mp4Child(data: ByteArray, parent: Mp4Box, type: String): Mp4Box? =
            mp4Boxes(data, parent.body, parent.end).firstOrNull { it.type == type }

        internal fun mp4Require(data: ByteArray, parent: Mp4Box, type: String): Mp4Box =
            mp4Child(data, parent, type) ?: throw Mp4StructureException()

        internal fun mp4Table(data: ByteArray, box: Mp4Box, skip: Int, width: Int): Mp4Table {
            if (box.end - box.body < skip + 4) throw Mp4StructureException()
            val countLong = u32(data, box.body + skip)
            val rowsOffset = box.body + skip + 4
            val rowsEnd = box.end
            if (countLong < 0L || countLong > Int.MAX_VALUE.toLong()) throw Mp4StructureException()
            val count = countLong.toInt()
            if (width > 0 && count > (rowsEnd - rowsOffset) / width) {
                throw Mp4StructureException()
            }
            return Mp4Table(rowsOffset, rowsEnd, count)
        }
    }
}
