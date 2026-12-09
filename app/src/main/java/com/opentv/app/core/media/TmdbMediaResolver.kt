package com.opentv.app.core.media

import com.opentv.app.core.network.OpenTvHttpClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.Request
import org.json.JSONArray
import org.json.JSONObject
import java.net.URLEncoder
import java.util.concurrent.ConcurrentHashMap

data class TmdbMediaArtwork(
    val posterUrl: String = "",
    val backdropUrl: String = "",
    val rating: String = "",
    val overview: String = "",
    val releaseYear: String = ""
)

/**
 * Resolves crisp, watermark-free 16:9 widescreen backdrops & high-resolution posters:
 * 1. TMDB API (`w1280` backdrop + `w780` poster) when a TMDB API key is configured.
 * 2. Zero-config Douban Rexxar official 16:9 widescreen cinema stills (1600x900) via doubanId or title suggest.
 * 3. Upgraded high-resolution poster fallback (`l_ratio_poster`).
 */
object TmdbMediaResolver {
    private const val TMDB_API_BASE = "https://api.themoviedb.org/3"
    private const val TMDB_POSTER_BASE = "https://image.tmdb.org/t/p/w780"
    private const val TMDB_BACKDROP_BASE = "https://image.tmdb.org/t/p/w1280"
    private const val DOUBAN_MOBILE_UA =
        "Mozilla/5.0 (iPhone; CPU iPhone OS 17_0 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/17.0 Mobile/15E148 Safari/604.1"

    private val cache = ConcurrentHashMap<String, TmdbMediaArtwork>()

    /**
     * Upgrades common low-res Douban thumbnail URLs to clean high-resolution posters.
     */
    fun upgradeFallbackPosterUrl(rawUrl: String): String {
        val url = rawUrl.trim()
        if (url.isBlank()) return ""
        return url
            .replace("/view/photo/s_ratio_poster/public/", "/view/photo/l_ratio_poster/public/")
            .replace("/view/photo/m_ratio_poster/public/", "/view/photo/l_ratio_poster/public/")
            .replace("/view/photo/sqxs/public/", "/view/photo/l/public/")
    }

    suspend fun resolveArtwork(
        title: String,
        year: String = "",
        doubanId: String = "",
        tmdbApiKey: String = "",
        fallbackPosterUrl: String = ""
    ): TmdbMediaArtwork = withContext(Dispatchers.IO) {
        val cleanTitle = normalizeSearchTitle(title)
        val upgradedFallback = upgradeFallbackPosterUrl(fallbackPosterUrl)
        if (cleanTitle.isBlank() && doubanId.isBlank()) {
            return@withContext TmdbMediaArtwork(posterUrl = upgradedFallback)
        }

        val apiKey = tmdbApiKey.trim()
        val cacheKey = "${cleanTitle.lowercase()}|${year.trim()}|${doubanId.trim()}|${apiKey.take(6)}"
        cache[cacheKey]?.let { return@withContext it }

        // 1. Try TMDB first if API key is configured
        val tmdbResult = if (apiKey.isNotBlank() && cleanTitle.isNotBlank()) {
            queryTmdbArtwork(cleanTitle, year, apiKey, upgradedFallback)
        } else {
            null
        }
        if (tmdbResult != null && tmdbResult.backdropUrl.isNotBlank()) {
            cache[cacheKey] = tmdbResult
            return@withContext tmdbResult
        }

        // 2. Zero-config Douban 16:9 widescreen HD still (1600x900)
        val resolvedDoubanId = doubanId.trim().ifBlank {
            if (cleanTitle.isNotBlank()) findDoubanSubjectId(cleanTitle, year) else ""
        }
        val doubanStillUrl = if (resolvedDoubanId.isNotBlank()) {
            fetchDoubanWidescreenStill(resolvedDoubanId)
        } else {
            ""
        }

        val finalArtwork = TmdbMediaArtwork(
            posterUrl = tmdbResult?.posterUrl?.ifBlank { upgradedFallback } ?: upgradedFallback,
            backdropUrl = doubanStillUrl,
            rating = tmdbResult?.rating.orEmpty(),
            overview = tmdbResult?.overview.orEmpty(),
            releaseYear = tmdbResult?.releaseYear.orEmpty()
        )
        cache[cacheKey] = finalArtwork
        finalArtwork
    }

    private fun queryTmdbArtwork(
        cleanTitle: String,
        year: String,
        apiKey: String,
        upgradedFallback: String
    ): TmdbMediaArtwork? {
        val encoded = runCatching { URLEncoder.encode(cleanTitle, "UTF-8") }.getOrDefault(cleanTitle)
        val url = "$TMDB_API_BASE/search/multi?api_key=$apiKey&language=zh-CN&include_adult=false&query=$encoded"

        return runCatching {
            val req = Request.Builder()
                .url(url)
                .header("Accept", "application/json")
                .build()
            OpenTvHttpClient.apiClient.newCall(req).execute().use { resp ->
                if (!resp.isSuccessful) return@runCatching null
                val body = resp.body?.string().orEmpty()
                if (body.isBlank()) return@runCatching null
                val root = JSONObject(body)
                val results = root.optJSONArray("results") ?: return@runCatching null
                if (results.length() == 0) return@runCatching null

                val targetYear = year.filter { it.isDigit() }.take(4)
                var bestObj: JSONObject? = null
                var bestScore = -1

                for (i in 0 until minOf(results.length(), 8)) {
                    val obj = results.optJSONObject(i) ?: continue
                    val mediaType = obj.optString("media_type")
                    if (mediaType != "movie" && mediaType != "tv") continue
                    val posterPath = obj.optString("poster_path")
                    val backdropPath = obj.optString("backdrop_path")
                    if (posterPath.isBlank() && backdropPath.isBlank()) continue

                    var score = 10
                    if (backdropPath.isNotBlank()) score += 12
                    if (posterPath.isNotBlank()) score += 8
                    val candTitle = obj.optString("title").ifBlank { obj.optString("name") }
                    if (candTitle.equals(cleanTitle, ignoreCase = true)) score += 25
                    val dateStr = obj.optString("release_date").ifBlank { obj.optString("first_air_date") }
                    val candYear = dateStr.take(4)
                    if (targetYear.isNotBlank() && candYear == targetYear) score += 20
                    if (score > bestScore) {
                        bestScore = score
                        bestObj = obj
                    }
                }

                val pick = bestObj ?: return@runCatching null
                val posterPath = pick.optString("poster_path").takeIf { it.startsWith("/") }
                val backdropPath = pick.optString("backdrop_path").takeIf { it.startsWith("/") }
                val vote = pick.optDouble("vote_average", 0.0)
                val ratingStr = if (vote > 0.1) String.format(java.util.Locale.US, "%.1f", vote) else ""
                val overview = pick.optString("overview").trim()
                val dateStr = pick.optString("release_date").ifBlank { pick.optString("first_air_date") }

                TmdbMediaArtwork(
                    posterUrl = posterPath?.let { "$TMDB_POSTER_BASE$it" } ?: upgradedFallback,
                    backdropUrl = backdropPath?.let { "$TMDB_BACKDROP_BASE$it" }.orEmpty(),
                    rating = ratingStr,
                    overview = overview,
                    releaseYear = dateStr.take(4)
                )
            }
        }.getOrNull()
    }

    private fun findDoubanSubjectId(cleanTitle: String, year: String): String {
        val encoded = runCatching { URLEncoder.encode(cleanTitle, "UTF-8") }.getOrDefault(cleanTitle)
        val url = "https://movie.douban.com/j/subject_suggest?q=$encoded"
        return runCatching {
            val req = Request.Builder()
                .url(url)
                .header("User-Agent", DOUBAN_MOBILE_UA)
                .header("Referer", "https://movie.douban.com/")
                .build()
            OpenTvHttpClient.apiClient.newCall(req).execute().use { resp ->
                if (!resp.isSuccessful) return@runCatching ""
                val body = resp.body?.string().orEmpty().trim()
                if (!body.startsWith("[")) return@runCatching ""
                val arr = JSONArray(body)
                if (arr.length() == 0) return@runCatching ""
                val targetYear = year.filter { it.isDigit() }.take(4)
                var fallbackId = ""
                for (i in 0 until minOf(arr.length(), 6)) {
                    val obj = arr.optJSONObject(i) ?: continue
                    val id = obj.optString("id").trim()
                    if (id.isBlank()) continue
                    if (fallbackId.isBlank()) fallbackId = id
                    val candTitle = obj.optString("title").trim()
                    val candYear = obj.optString("year").trim()
                    if (candTitle.equals(cleanTitle, ignoreCase = true) &&
                        (targetYear.isBlank() || candYear == targetYear)
                    ) {
                        return@runCatching id
                    }
                }
                fallbackId
            }
        }.getOrDefault("")
    }

    /**
     * Fetches a crisp 16:9 horizontal cinema still (e.g. 1600x900) from Douban's official photo API.
     */
    private fun fetchDoubanWidescreenStill(doubanId: String): String {
        val url = "https://m.douban.com/rexxar/api/v2/movie/$doubanId/photos?start=0&count=12&type=S"
        return runCatching {
            val req = Request.Builder()
                .url(url)
                .header("User-Agent", DOUBAN_MOBILE_UA)
                .header("Referer", "https://m.douban.com/movie/subject/$doubanId/")
                .build()
            OpenTvHttpClient.apiClient.newCall(req).execute().use { resp ->
                if (!resp.isSuccessful) return@runCatching ""
                val body = resp.body?.string().orEmpty()
                if (body.isBlank()) return@runCatching ""
                val photos = JSONObject(body).optJSONArray("photos") ?: return@runCatching ""

                var bestUrl = ""
                var bestScore = -1.0
                for (i in 0 until photos.length()) {
                    val p = photos.optJSONObject(i) ?: continue
                    val large = p.optJSONObject("image")?.optJSONObject("large") ?: continue
                    val imgUrl = large.optString("url").trim()
                    val w = large.optInt("width", 0)
                    val h = large.optInt("height", 0)
                    if (imgUrl.isBlank() || w <= 0 || h <= 0) continue
                    val ratio = w.toDouble() / h.toDouble()
                    // Only pick true landscape widescreen stills (width > height, ratio >= 1.35)
                    if (ratio < 1.35 || w < 800) continue
                    // Prefer 16:9 (~1.78) and highest width
                    val ratioCloseness = 1.0 - kotlin.math.abs(ratio - 1.777).coerceAtMost(1.0)
                    val score = w.toDouble() + ratioCloseness * 600.0
                    if (score > bestScore) {
                        bestScore = score
                        bestUrl = imgUrl
                    }
                }
                bestUrl
            }
        }.getOrDefault("")
    }

    private fun normalizeSearchTitle(raw: String): String {
        return raw
            .replace(Regex("[（(【\\[].*?[）)】\\]]"), " ")
            .replace(Regex("第[一二三四五六七八九十0-9]+[季部]"), " ")
            .replace(Regex("\\b(1080p|4k|hdr|hd|bd|ts|tc|国语|粤语|中字|未删减)\\b", RegexOption.IGNORE_CASE), " ")
            .replace(Regex("\\s+"), " ")
            .trim()
    }
}
