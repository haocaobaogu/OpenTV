package com.opentv.app.core.db

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "live_channels",
    indices = [
        Index(value = ["category"]),
        Index(value = ["pinyinInitials"]),
        Index(value = ["number"])
    ]
)
data class LiveChannelEntity(
    @PrimaryKey val id: String,
    val name: String,
    val pinyinInitials: String,
    val category: String,
    val routesJson: String,
    val number: Int,
    val logoUrl: String,
    val catchupType: String = "",
    val catchupSource: String = "",
    val headersJson: String = ""
)

@Entity(
    tableName = "live_route_health",
    indices = [Index(value = ["channelId"])]
)
data class LiveRouteHealthEntity(
    @PrimaryKey val urlHash: String,
    val channelId: String,
    val url: String,
    val latencyMs: Int = 0,
    val successCount: Int = 0,
    val failCount: Int = 0,
    val lastSuccessAt: Long = 0L,
    val lastFailAt: Long = 0L,
    val cooldownUntilMs: Long = 0L,
    val videoWidth: Int = 0,
    val videoHeight: Int = 0
)

@Entity(
    tableName = "epg_programs",
    indices = [Index(value = ["channelKey", "startMs", "endMs"])]
)
data class EpgProgramEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val channelKey: String,
    val title: String,
    val startMs: Long,
    val endMs: Long,
    val description: String = ""
)

@Entity(tableName = "vod_probe_cache")
data class VodProbeCacheEntity(
    @PrimaryKey val urlHash: String,
    val url: String,
    val width: Int,
    val height: Int,
    val fps: Float,
    val bitrateKbps: Int,
    val effectiveBitrateKbps: Int,
    val bpp: Float,
    val codec: String,
    val isHdr: Boolean,
    val isEncrypted: Boolean,
    val latencyMs: Int,
    val playable: Boolean,
    val qualityScore: Int,
    val probedAtMs: Long
)

@Entity(tableName = "vod_site_health")
data class VodSiteHealthEntity(
    @PrimaryKey val siteId: String,
    val avgLatencyMs: Int = 0,
    val successCount: Int = 0,
    val failCount: Int = 0,
    val lastCheckedAtMs: Long = 0L
)

@Entity(
    tableName = "vod_watch_history",
    indices = [Index(value = ["updatedAt"])]
)
data class VodWatchRecordEntity(
    @PrimaryKey val itemId: String,
    val title: String,
    val siteId: String,
    val siteName: String,
    val posterUrl: String,
    val episodeIdx: Int,
    val episodeName: String,
    val positionMs: Long,
    val durationMs: Long,
    val updatedAt: Long,
    val subtitleUrl: String = "",
    val subtitleOffsetMs: Long = 0L,
    val audioTrackId: String = ""
)

@Entity(
    tableName = "vod_favorites",
    indices = [Index(value = ["savedAt"])]
)
data class VodFavoriteEntity(
    @PrimaryKey val itemId: String,
    val title: String,
    val siteId: String,
    val siteName: String,
    val posterUrl: String,
    val typeName: String,
    val year: String,
    val remarks: String,
    val savedAt: Long
)

@Entity(tableName = "live_favorites")
data class LiveFavoriteEntity(
    @PrimaryKey val channelId: String,
    val savedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "fm_favorites")
data class FmFavoriteEntity(
    @PrimaryKey val stationId: String,
    val savedAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "search_history",
    indices = [Index(value = ["searchedAt"])]
)
data class SearchHistoryEntity(
    @PrimaryKey val keyword: String,
    val searchedAt: Long = System.currentTimeMillis()
)
