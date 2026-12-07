package com.opentv.app.core.drama

data class DramaChannel(
    val label: String,
    val wire: String,
    val isRank: Boolean = false,
    val isHistory: Boolean = false
) {
    companion object {
        val ALL: List<DramaChannel> = listOf(
            DramaChannel(label = "推荐", wire = ""),
            DramaChannel(label = "短剧", wire = "真人剧"),
            DramaChannel(label = "漫剧", wire = "漫剧"),
            DramaChannel(label = "电影", wire = "电影"),
            DramaChannel(label = "热榜", wire = "", isRank = true),
            DramaChannel(label = "历史", wire = "", isHistory = true)
        )
    }
}

data class DramaWatchRecord(
    val seriesId: String,
    val title: String,
    val coverUrl: String = "",
    val kind: String = "短剧",
    val category: String = "",
    val episodeCount: Int = 0,
    val episodeIdx: Int = 0,
    val episodeNumber: Int = 1,
    val watchedAtMs: Long = 0L
) {
    fun toDramaItem(): DramaItem = DramaItem(
        id = seriesId,
        title = title,
        kind = kind,
        category = category.ifBlank { kind },
        episodeCount = episodeCount,
        coverUrl = coverUrl
    )
}

data class DramaFavoriteRecord(
    val seriesId: String,
    val title: String,
    val coverUrl: String = "",
    val kind: String = "短剧",
    val category: String = "",
    val episodeCount: Int = 0,
    val savedAtMs: Long = 0L
) {
    fun toDramaItem(): DramaItem = DramaItem(
        id = seriesId,
        title = title,
        kind = kind,
        category = category.ifBlank { kind },
        episodeCount = episodeCount,
        coverUrl = coverUrl
    )
}

data class DramaItem(
    val id: String,
    val title: String,
    val kind: String = "短剧",
    val category: String = "",
    val tags: List<String> = emptyList(),
    val episodeCount: Int = 0,
    val description: String = "",
    val coverUrl: String = "",
    val followCountLabel: String = "",
    val isMultiSeason: Boolean = false
)

data class DramaEpisode(
    val id: String,
    val seriesId: String,
    val number: Int,
    val title: String,
    val playable: Boolean = true,
    val vertical: Boolean = true,
    val coverUrl: String = ""
)

data class DramaStream(
    val definition: String,
    val quality: String = "",
    val codec: String = "",
    val width: Int = 0,
    val height: Int = 0,
    val bitrate: Int = 0,
    val url: String,
    val backupUrl: String = "",
    val hls: Boolean = false,
    val dash: Boolean = false,
    val protected: Boolean = false,
    val encryption: String = ""
) {
    val isUndecodable: Boolean
        get() = codec.equals("bytevc2", ignoreCase = true)

    fun canPlay(hasKey: Boolean): Boolean =
        url.isNotBlank() && !isUndecodable && (!protected || hasKey)

    val displayLabel: String
        get() = buildString {
            append(definition.ifBlank { if (height > 0) "${height}p" else "默认" })
            if (hls) append(" · HLS")
            else if (dash) append(" · DASH")
        }
}

data class DramaPlaybackBundle(
    val episodeId: String,
    val streams: List<DramaStream>,
    val contentKeyHex: String = "",
    val expiresAt: Long = 0L,
    val durationSeconds: Int = 0
) {
    val hasKey: Boolean
        get() = contentKeyHex.length == 32

    fun playableStreams(): List<DramaStream> =
        streams.filter { it.canPlay(hasKey) }
            .sortedWith(
                compareBy<DramaStream> { it.protected }
                    .thenByDescending { it.height }
                    .thenByDescending { it.bitrate }
            )

    fun bestStream(preferredDefinition: String? = null): DramaStream? {
        val candidates = playableStreams()
        if (candidates.isEmpty()) return null
        if (!preferredDefinition.isNullOrBlank()) {
            val matched = candidates.firstOrNull {
                it.definition.equals(preferredDefinition, ignoreCase = true)
            }
            if (matched != null) return matched
        }
        return candidates.first()
    }

    val allUndecodable: Boolean
        get() {
            val withUrl = streams.filter { it.url.isNotBlank() }
            return withUrl.isNotEmpty() && withUrl.all { it.isUndecodable }
        }
}

data class DramaPage(
    val items: List<DramaItem>,
    val cursor: String = "",
    val hasMore: Boolean = false
)

data class DramaDetail(
    val drama: DramaItem,
    val episodes: List<DramaEpisode>,
    val recommendations: List<DramaItem> = emptyList()
)

data class DramaState(
    val activeChannelLabel: String = "推荐",
    val items: List<DramaItem> = emptyList(),
    val cursor: String = "",
    val hasMore: Boolean = false,
    val isLoading: Boolean = false,
    val isLoadingMore: Boolean = false,
    val errorMessage: String? = null,
    val isSearchOpen: Boolean = false,
    val searchQuery: String = "",
    val submittedQuery: String = "",
    val searchResults: List<DramaItem> = emptyList(),
    val isSearching: Boolean = false,
    val selectedDrama: DramaItem? = null,
    val detail: DramaDetail? = null,
    val isLoadingDetail: Boolean = false,
    val detailError: String? = null,
    val isFullscreen: Boolean = false,
    val activeEpisodeIdx: Int = 0,
    val activeBundle: DramaPlaybackBundle? = null,
    val activeStream: DramaStream? = null,
    val usingBackupUrl: Boolean = false,
    val isResolvingEpisode: Boolean = false,
    val episodeError: String? = null,
    val showEpisodeDrawer: Boolean = false,
    val showQualityDrawer: Boolean = false,
    val watchHistory: Map<String, Int> = emptyMap(),
    val watchRecords: List<DramaWatchRecord> = emptyList(),
    val favorites: List<DramaFavoriteRecord> = emptyList(),
    val favoriteIds: Set<String> = emptySet(),
    val focusedDrama: DramaItem? = null
)
