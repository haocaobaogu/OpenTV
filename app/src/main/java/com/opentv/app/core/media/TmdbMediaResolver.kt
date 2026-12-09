package com.opentv.app.core.media

import com.opentv.app.core.network.OpenTvHttpClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.Request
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
 * Resolves clean, watermark-free high-resolution posters (w780) and 16:9 cinema backdrops (w1280)
 * from TMDB (when an API key is configured) and upgrades low-res Douban/MacCMS poster URLs
 * automatically as a zero-config fallback.
 */
object TmdbMediaResolver {
    private const val TMDB_API_BASE = "https://api.themoviedb.org/3"
    private const val TMDB_POSTER_BASE = "https://image.tmdb.org/t/p/w780"
    private const val TMDB_BACKDROP_BASE = "https://image.tmdb.org/t/p/w1280"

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
        tmdbApiKey: String = "",
        fallbackPosterUrl: String = ""
    ): TmdbMediaArtwork = withContext(Dispatchers.IO) {
        val cleanTitle = normalizeSearchTitle(title)
        val upgradedFallback = upgradeFallbackPosterUrl(fallbackPosterUrl)
        if (cleanTitle.isBlank()) {
            return@withContext TmdbMediaArtwork(posterUrl = upgradedFallback)
        }

        val apiKey = tmdbApiKey.trim()
        if (apiKey.isBlank()) {
            return@withContext TmdbMediaArtwork(posterUrl = upgradedFallback)
        }

        val cacheKey = "${cleanTitle.lowercase()}|${year.trim()}|${apiKey.take(6)}"
        cache[cacheKey]?.let { return@withContext it }

        val encoded = runCatching { URLEncoder.encode(cleanTitle, "UTF-8") }.getOrDefault(cleanTitle)
        val url = "$TMDB_API_BASE/search/multi?api_key=$apiKey&language=zh-CN&include_adult=false&query=$encoded"

        val resolved = runCatching {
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
        }.getOrNull() ?: TmdbMediaArtwork(posterUrl = upgradedFallback)

        cache[cacheKey] = resolved
        resolved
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
