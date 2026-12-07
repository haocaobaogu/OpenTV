package com.opentv.app.core.drama

import android.content.Context
import kotlinx.coroutines.delay
import org.json.JSONArray
import org.json.JSONObject
import java.util.Locale
import java.util.concurrent.ConcurrentHashMap

class DramaRepository(context: Context) {
    private val runtimeConfig = DramaRuntimeConfig(context.applicationContext)
    private val sdk = OpenHongguoClient(context.applicationContext, runtimeConfig)
    private val historyPrefs =
        context.applicationContext.getSharedPreferences(HISTORY_PREF_NAME, Context.MODE_PRIVATE)

    private data class CachedDetail(val detail: DramaDetail, val cachedAtMs: Long)
    private data class CachedBundle(val bundle: DramaPlaybackBundle, val cachedAtMs: Long)

    private val detailCache = ConcurrentHashMap<String, CachedDetail>()
    private val bundleCache = ConcurrentHashMap<String, CachedBundle>()

    suspend fun discover(channelWire: String, cursor: String = ""): DramaPage {
        val opts = JSONObject().apply {
            if (channelWire.isNotBlank()) put("channel", channelWire)
            if (cursor.isNotBlank()) put("cursor", cursor)
        }
        val result = sdk.call("discover", JSONArray().put(opts)) as? JSONObject ?: JSONObject()
        val itemsArr = result.optJSONArray("items") ?: JSONArray()
        val items = buildList {
            for (i in 0 until itemsArr.length()) {
                val obj = itemsArr.optJSONObject(i) ?: continue
                add(parseSeriesSummary(obj, fallbackKind = channelWire.ifBlank { "短剧" }))
            }
        }
        val nextCursor = result.optString("cursor", "")
        val hasMore = result.optBoolean("has_more", false) && nextCursor.isNotBlank()
        return DramaPage(items = items, cursor = nextCursor, hasMore = hasMore)
    }

    suspend fun hotRank(cursor: String = ""): DramaPage {
        val query = JSONObject().apply {
            if (cursor.isNotBlank()) put("cursor", cursor)
        }
        val result = sdk.call("shortRank", JSONArray().put(query)) as? JSONObject ?: JSONObject()
        val itemsArr = result.optJSONArray("items") ?: JSONArray()
        val items = buildList {
            for (i in 0 until itemsArr.length()) {
                val obj = itemsArr.optJSONObject(i) ?: continue
                val seriesId = obj.optString("series_id", "")
                val title = obj.optString("title", "")
                if (seriesId.isNotBlank() && title.isNotBlank()) {
                    val detailsArr = obj.optJSONArray("details")
                    val tags = buildList {
                        if (detailsArr != null) {
                            for (j in 0 until detailsArr.length()) {
                                val t = detailsArr.optString(j, "").trim()
                                if (t.isNotBlank()) add(t)
                            }
                        }
                    }
                    val rank = obj.optInt("rank", 0)
                    val category = tags.firstOrNull() ?: if (rank > 0) "热榜 #$rank" else "热榜"
                    add(
                        DramaItem(
                            id = seriesId,
                            title = title,
                            kind = "短剧",
                            category = category,
                            tags = tags,
                            episodeCount = obj.optInt("episode_count", 0),
                            description = obj.optString("intro", ""),
                            coverUrl = obj.optString("cover_url", ""),
                            followCountLabel = obj.optString("score", "")
                        )
                    )
                }
            }
        }
        val nextCursor = result.optString("cursor", "")
        val hasMore = result.optBoolean("has_more", false) && nextCursor.isNotBlank()
        return DramaPage(items = items, cursor = nextCursor, hasMore = hasMore)
    }

    suspend fun search(query: String, cursor: String = ""): DramaPage {
        val trimmed = query.trim()
        if (trimmed.isBlank()) return DramaPage(emptyList())
        val opts = JSONObject().apply {
            put("pageSize", 20)
            if (cursor.isNotBlank()) put("cursor", cursor)
        }
        val args = JSONArray().put(trimmed).put(opts)
        val result = sdk.call("search", args) as? JSONObject ?: JSONObject()
        val itemsArr = result.optJSONArray("items") ?: JSONArray()
        val summaries = buildList {
            for (i in 0 until itemsArr.length()) {
                val obj = itemsArr.optJSONObject(i) ?: continue
                if (obj.optInt("episode_count", 0) > 0) {
                    add(obj)
                }
            }
        }
        val detailMap = fetchBatchSeries(summaries.mapNotNull {
            it.optString("id", "").takeIf { id -> id.isNotBlank() }
        })
        val items = summaries.map { obj ->
            val id = obj.optString("id", "")
            val seriesObj = detailMap[id]
            val contentType = seriesObj?.optInt("content_type", 0) ?: 0
            val kind = kindForContentType(contentType)
            val coverUrl = seriesObj?.optString("cover_url", "")?.takeIf { it.isNotBlank() }
                ?: obj.optString("cover_url", "")
            val isMultiSeason = seriesObj?.optBoolean("is_multi_season", false) ?: false
            parseSeriesSummary(
                obj = obj,
                fallbackKind = kind,
                overrideCoverUrl = coverUrl,
                isMultiSeason = isMultiSeason
            )
        }
        val nextCursor = result.optString("cursor", "")
        val hasMore = result.optBoolean("has_more", false) && nextCursor.isNotBlank()
        return DramaPage(items = items, cursor = nextCursor, hasMore = hasMore)
    }

    private suspend fun fetchBatchSeries(ids: List<String>): Map<String, JSONObject> {
        if (ids.isEmpty()) return emptyMap()
        return runCatching {
            val idArray = JSONArray().apply { ids.forEach { put(it) } }
            val result = sdk.call("getSeriesBatch", JSONArray().put(idArray)) as? JSONArray
                ?: return emptyMap()
            buildMap {
                for (i in 0 until result.length()) {
                    val item = result.optJSONObject(i) ?: continue
                    val series = item.optJSONObject("series") ?: continue
                    val id = series.optString("id", "")
                    if (id.isNotBlank()) put(id, series)
                }
            }
        }.getOrDefault(emptyMap())
    }

    suspend fun getSeriesDetail(seriesId: String): DramaDetail {
        val now = System.currentTimeMillis()
        val cached = detailCache[seriesId]
        if (cached != null && now - cached.cachedAtMs < DETAIL_CACHE_TTL_MS) {
            return cached.detail
        }

        val seriesObj = sdk.call("getSeries", JSONArray().put(seriesId)) as? JSONObject
            ?: throw DramaApiException("CONTENT_UNAVAILABLE", "剧集详情为空")
        val drama = parseSeries(seriesObj)

        val episodes = mutableListOf<DramaEpisode>()
        var cursor = ""
        for (page in 0 until 10) {
            val epOpts = JSONObject().apply {
                put("pageSize", 100)
                if (cursor.isNotBlank()) put("cursor", cursor)
            }
            val epRes = sdk.call("listEpisodes", JSONArray().put(seriesId).put(epOpts)) as? JSONObject
                ?: break
            val epArr = epRes.optJSONArray("items") ?: JSONArray()
            for (i in 0 until epArr.length()) {
                val epObj = epArr.optJSONObject(i) ?: continue
                episodes.add(parseEpisode(epObj, seriesId))
            }
            val hasMore = epRes.optBoolean("has_more", false)
            val nextCursor = epRes.optString("cursor", "")
            if (!hasMore || nextCursor.isBlank() || nextCursor == cursor) break
            cursor = nextCursor
        }
        episodes.sortBy { it.number }

        val recommendations = runCatching {
            val recRes = sdk.call("seriesRecommend", JSONArray().put(seriesId)) as? JSONObject
            val recArr = recRes?.optJSONArray("items") ?: JSONArray()
            buildList {
                for (i in 0 until recArr.length()) {
                    val obj = recArr.optJSONObject(i) ?: continue
                    add(parseSeriesSummary(obj, fallbackKind = drama.kind))
                }
            }
        }.getOrDefault(emptyList())

        val detail = DramaDetail(drama = drama, episodes = episodes, recommendations = recommendations)
        detailCache[seriesId] = CachedDetail(detail, System.currentTimeMillis())
        return detail
    }

    suspend fun resolvePlayback(episodeId: String): DramaPlaybackBundle {
        val nowSec = System.currentTimeMillis() / 1000L
        val cached = bundleCache[episodeId]?.bundle
        if (cached != null && (cached.expiresAt <= 0L || nowSec < cached.expiresAt - 120L)) {
            return cached
        }

        val channel = runtimeConfig.ensureLoaded().playbackChannel
        val args = JSONArray()
            .put(episodeId)
            .put(JSONObject().put("channel", channel))

        var lastError: DramaApiException? = null
        val backoffMs = longArrayOf(350L, 900L)
        for (attempt in 0..backoffMs.size) {
            try {
                val raw = sdk.call("resolvePlayback", args) as? JSONObject
                    ?: throw DramaApiException("CONTENT_UNAVAILABLE", "播放解析返回为空")
                val bundle = parsePlaybackBundle(raw, episodeId)
                if (bundle.streams.any { it.canPlay(bundle.hasKey) }) {
                    bundleCache[episodeId] = CachedBundle(bundle, System.currentTimeMillis())
                }
                return bundle
            } catch (e: DramaApiException) {
                lastError = e
                val retryable = e.code in setOf("RATE_LIMITED", "TRANSPORT", "ANONYMOUS_LIMITED")
                if (!retryable || attempt >= backoffMs.size) {
                    throw e
                }
                delay(backoffMs[attempt])
            }
        }
        throw (lastError ?: DramaApiException("UNKNOWN", "播放解析失败"))
    }

    fun loadWatchHistory(): Map<String, Int> {
        val records = loadWatchRecords()
        if (records.isNotEmpty()) {
            return records.associate { it.seriesId to it.episodeIdx }
        }
        val raw = historyPrefs.getString(KEY_HISTORY_JSON, null) ?: return emptyMap()
        return runCatching {
            val obj = JSONObject(raw)
            buildMap {
                val keys = obj.keys()
                while (keys.hasNext()) {
                    val k = keys.next()
                    put(k, obj.optInt(k, 0).coerceAtLeast(0))
                }
            }
        }.getOrDefault(emptyMap())
    }

    fun loadWatchRecords(): List<DramaWatchRecord> {
        val raw = historyPrefs.getString(KEY_HISTORY_RECORDS_V2, null) ?: return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val obj = arr.optJSONObject(i) ?: continue
                    val id = obj.optString("series_id", "")
                    val title = obj.optString("title", "")
                    if (id.isNotBlank() && title.isNotBlank()) {
                        add(
                            DramaWatchRecord(
                                seriesId = id,
                                title = title,
                                coverUrl = obj.optString("cover_url", ""),
                                kind = obj.optString("kind", "短剧"),
                                category = obj.optString("category", ""),
                                episodeCount = obj.optInt("episode_count", 0),
                                episodeIdx = obj.optInt("episode_idx", 0).coerceAtLeast(0),
                                episodeNumber = obj.optInt("episode_number", 1).coerceAtLeast(1),
                                watchedAtMs = obj.optLong("watched_at_ms", 0L)
                            )
                        )
                    }
                }
            }
        }.getOrDefault(emptyList())
    }

    fun saveWatchRecord(record: DramaWatchRecord): List<DramaWatchRecord> {
        if (record.seriesId.isBlank()) return loadWatchRecords()
        val existing = loadWatchRecords().filterNot { it.seriesId == record.seriesId }
        val updated = (listOf(record) + existing).take(MAX_HISTORY_ITEMS)
        val arr = JSONArray()
        updated.forEach { r ->
            arr.put(
                JSONObject().apply {
                    put("series_id", r.seriesId)
                    put("title", r.title)
                    put("cover_url", r.coverUrl)
                    put("kind", r.kind)
                    put("category", r.category)
                    put("episode_count", r.episodeCount)
                    put("episode_idx", r.episodeIdx)
                    put("episode_number", r.episodeNumber)
                    put("watched_at_ms", r.watchedAtMs)
                }
            )
        }
        historyPrefs.edit().putString(KEY_HISTORY_RECORDS_V2, arr.toString()).apply()
        saveWatchedEpisode(record.seriesId, record.episodeIdx)
        return updated
    }

    fun clearWatchRecords() {
        historyPrefs.edit()
            .remove(KEY_HISTORY_RECORDS_V2)
            .remove(KEY_HISTORY_JSON)
            .apply()
    }

    fun saveWatchedEpisode(seriesId: String, episodeIdx: Int) {
        if (seriesId.isBlank()) return
        val current = loadWatchHistory().toMutableMap()
        current.remove(seriesId)
        val ordered = LinkedHashMap<String, Int>()
        ordered[seriesId] = episodeIdx.coerceAtLeast(0)
        current.entries.take(MAX_HISTORY_ITEMS - 1).forEach { (k, v) ->
            ordered[k] = v
        }
        val json = JSONObject().apply {
            ordered.forEach { (k, v) -> put(k, v) }
        }
        historyPrefs.edit().putString(KEY_HISTORY_JSON, json.toString()).apply()
    }

    fun loadFavorites(): List<DramaFavoriteRecord> {
        val raw = historyPrefs.getString(KEY_FAVORITES_JSON, null) ?: return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val obj = arr.optJSONObject(i) ?: continue
                    val id = obj.optString("series_id", "")
                    val title = obj.optString("title", "")
                    if (id.isNotBlank() && title.isNotBlank()) {
                        add(
                            DramaFavoriteRecord(
                                seriesId = id,
                                title = title,
                                coverUrl = obj.optString("cover_url", ""),
                                kind = obj.optString("kind", "短剧"),
                                category = obj.optString("category", ""),
                                episodeCount = obj.optInt("episode_count", 0),
                                savedAtMs = obj.optLong("saved_at_ms", 0L)
                            )
                        )
                    }
                }
            }
        }.getOrDefault(emptyList())
    }

    fun saveFavorites(records: List<DramaFavoriteRecord>) {
        val arr = JSONArray()
        records.take(MAX_FAVORITE_ITEMS).forEach { r ->
            arr.put(
                JSONObject().apply {
                    put("series_id", r.seriesId)
                    put("title", r.title)
                    put("cover_url", r.coverUrl)
                    put("kind", r.kind)
                    put("category", r.category)
                    put("episode_count", r.episodeCount)
                    put("saved_at_ms", r.savedAtMs)
                }
            )
        }
        historyPrefs.edit().putString(KEY_FAVORITES_JSON, arr.toString()).apply()
    }

    private fun parseSeriesSummary(
        obj: JSONObject,
        fallbackKind: String,
        overrideCoverUrl: String? = null,
        isMultiSeason: Boolean = false
    ): DramaItem {
        val category = obj.optString("category", "").trim()
        val kind = when (fallbackKind) {
            "真人剧" -> "短剧"
            "推荐", "" -> "短剧"
            else -> fallbackKind
        }
        return DramaItem(
            id = obj.optString("id", ""),
            title = obj.optString("title", ""),
            kind = kind,
            category = category.ifBlank { kind },
            tags = listOf(category.ifBlank { kind }),
            episodeCount = obj.optInt("episode_count", 0),
            description = obj.optString("description", ""),
            coverUrl = overrideCoverUrl ?: obj.optString("cover_url", ""),
            isMultiSeason = isMultiSeason
        )
    }

    private fun parseSeries(obj: JSONObject): DramaItem {
        val contentType = obj.optInt("content_type", 0)
        val kind = kindForContentType(contentType)
        val category = obj.optString("category", "").trim()
        val subtitlesArr = obj.optJSONArray("subtitles")
        val tags = buildList {
            if (subtitlesArr != null) {
                for (i in 0 until subtitlesArr.length()) {
                    val t = subtitlesArr.optString(i, "").trim()
                    if (t.isNotBlank()) add(t)
                }
            }
            if (isEmpty()) {
                add(category.ifBlank { kind })
            }
        }
        val followCount = obj.optLong("follow_count", 0L)
        return DramaItem(
            id = obj.optString("id", ""),
            title = obj.optString("title", ""),
            kind = kind,
            category = category.ifBlank { kind },
            tags = tags,
            episodeCount = obj.optInt("episode_count", 0),
            description = obj.optString("description", ""),
            coverUrl = obj.optString("cover_url", ""),
            followCountLabel = if (followCount > 0L) formatCount(followCount) else "",
            isMultiSeason = obj.optBoolean("is_multi_season", false)
        )
    }

    private fun parseEpisode(obj: JSONObject, fallbackSeriesId: String): DramaEpisode {
        val num = obj.optInt("number", 0)
        val rawTitle = obj.optString("title", "").trim()
        return DramaEpisode(
            id = obj.optString("id", ""),
            seriesId = obj.optString("series_id", "").ifBlank { fallbackSeriesId },
            number = num,
            title = rawTitle.ifBlank { "第${num}集" },
            playable = obj.optBoolean("playable", true),
            vertical = obj.optBoolean("vertical", true),
            coverUrl = obj.optString("cover_url", "")
        )
    }

    private fun parsePlaybackBundle(raw: JSONObject, fallbackEpisodeId: String): DramaPlaybackBundle {
        val playback = raw.optJSONObject("playback") ?: JSONObject()
        val contentKeyObj = raw.optJSONObject("contentKey")
        val contentKeyHex = contentKeyObj?.optString("key", "")?.trim().orEmpty()
        val streamsArr = playback.optJSONArray("streams") ?: JSONArray()
        val streams = buildList {
            for (i in 0 until streamsArr.length()) {
                val s = streamsArr.optJSONObject(i) ?: continue
                add(
                    DramaStream(
                        definition = s.optString("definition", ""),
                        quality = s.optString("quality", ""),
                        codec = s.optString("codec", ""),
                        width = s.optInt("width", 0),
                        height = s.optInt("height", 0),
                        bitrate = s.optInt("bitrate", 0),
                        url = s.optString("url", ""),
                        backupUrl = s.optString("backup_url", ""),
                        hls = s.optBoolean("hls", false),
                        dash = s.optBoolean("dash", false),
                        protected = s.optBoolean("protected", false),
                        encryption = s.optString("encryption", "")
                    )
                )
            }
        }
        return DramaPlaybackBundle(
            episodeId = playback.optString("episode_id", "").ifBlank { fallbackEpisodeId },
            streams = streams,
            contentKeyHex = contentKeyHex,
            expiresAt = playback.optLong("expires_at", 0L),
            durationSeconds = playback.optInt("duration_seconds", 0)
        )
    }

    private fun kindForContentType(contentType: Int): String = when (contentType) {
        1004 -> "漫剧"
        5 -> "电影"
        6 -> "电视剧"
        else -> "短剧"
    }

    private fun formatCount(value: Long): String {
        return when {
            value >= 100_000_000L -> {
                val yi = value / 100_000_000.0
                if (yi >= 10.0) String.format(Locale.US, "%.0f亿", yi)
                else String.format(Locale.US, "%.2f亿", yi)
            }
            value >= 10_000L -> {
                val wan = value / 10_000.0
                if (wan >= 10.0) String.format(Locale.US, "%.0f万", wan)
                else String.format(Locale.US, "%.1f万", wan)
            }
            else -> value.toString()
        }
    }

    companion object {
        private const val DETAIL_CACHE_TTL_MS = 10 * 60 * 1000L
        private const val HISTORY_PREF_NAME = "drama_watch_history"
        private const val KEY_HISTORY_JSON = "history_v1"
        private const val KEY_HISTORY_RECORDS_V2 = "history_records_v2"
        private const val KEY_FAVORITES_JSON = "favorites_v1"
        private const val MAX_HISTORY_ITEMS = 120
        private const val MAX_FAVORITE_ITEMS = 200
    }
}
