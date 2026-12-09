package com.opentv.app.core.db

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.opentv.app.model.AppSettings
import com.opentv.app.model.AspectMode
import com.opentv.app.model.InteractionModePreference
import com.opentv.app.model.SubtitleStyleSettings
import com.opentv.app.model.VideoEnhanceMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.openTvDataStore: DataStore<Preferences> by preferencesDataStore(name = "opentv_settings")

class SettingsDataStore(context: Context) {
    private val dataStore = context.applicationContext.openTvDataStore

    private object Keys {
        val HIGHEST_QUALITY = booleanPreferencesKey("highest_quality")
        val ASPECT_MODE = stringPreferencesKey("aspect_mode")
        val VOD_ASPECT_MODE = stringPreferencesKey("vod_aspect_mode")
        val PLAYBACK_RATE = floatPreferencesKey("playback_rate")
        val AUTO_FAILOVER = booleanPreferencesKey("auto_failover")
        val AUTO_PLAY_NEXT = booleanPreferencesKey("auto_play_next")
        val AUTO_CHECK_UPDATE = booleanPreferencesKey("auto_check_update")
        val LOUDNESS_BALANCE = booleanPreferencesKey("loudness_balance")
        val ALWAYS_ON_CLOCK = booleanPreferencesKey("always_on_clock")
        val AFR_ENABLED = booleanPreferencesKey("afr_enabled")
        val AUDIO_PASSTHROUGH = booleanPreferencesKey("audio_passthrough")
        val UDPXY_BASE_URL = stringPreferencesKey("udpxy_base_url")
        val HDR_TONE_MAPPING_COMPAT = booleanPreferencesKey("hdr_tone_mapping_compat")
        val INTERACTION_MODE = stringPreferencesKey("interaction_mode")
        val VIDEO_ENHANCE_MODE = stringPreferencesKey("video_enhance_mode")
        val TMDB_API_KEY = stringPreferencesKey("tmdb_api_key")

        val SUB_ENABLED = booleanPreferencesKey("sub_enabled")
        val SUB_FONT_SP = intPreferencesKey("sub_font_sp")
        val SUB_COLOR = longPreferencesKey("sub_color")
        val SUB_BG_ALPHA = floatPreferencesKey("sub_bg_alpha")
        val SUB_BOTTOM_DP = intPreferencesKey("sub_bottom_dp")
        val SUB_OUTLINE = booleanPreferencesKey("sub_outline")
        val SUB_BOLD = booleanPreferencesKey("sub_bold")

        val LAST_LIVE_CHANNEL_ID = stringPreferencesKey("last_live_channel_id")
        val LAST_FM_STATION_ID = stringPreferencesKey("last_fm_station_id")
        val CHILD_LOCK_PIN = stringPreferencesKey("child_lock_pin")
        val MIGRATED_FROM_PREFS = booleanPreferencesKey("migrated_from_prefs_v1")
    }

    val settingsFlow: Flow<AppSettings> = dataStore.data.map { p -> mapSettings(p) }

    suspend fun loadSettings(): AppSettings = mapSettings(dataStore.data.first())

    suspend fun saveSettings(s: AppSettings) {
        dataStore.edit { p ->
            p[Keys.HIGHEST_QUALITY] = s.highestQuality
            p[Keys.ASPECT_MODE] = s.aspectMode.name
            p[Keys.VOD_ASPECT_MODE] = s.vodAspectMode.name
            p[Keys.PLAYBACK_RATE] = s.playbackRate
            p[Keys.AUTO_FAILOVER] = s.autoFailover
            p[Keys.AUTO_PLAY_NEXT] = s.autoPlayNextEpisode
            p[Keys.AUTO_CHECK_UPDATE] = s.autoCheckUpdate
            p[Keys.LOUDNESS_BALANCE] = s.loudnessBalance
            p[Keys.ALWAYS_ON_CLOCK] = s.alwaysOnClock
            p[Keys.AFR_ENABLED] = s.afrEnabled
            p[Keys.AUDIO_PASSTHROUGH] = s.audioPassthrough
            p[Keys.UDPXY_BASE_URL] = s.udpxyBaseUrl
            p[Keys.HDR_TONE_MAPPING_COMPAT] = s.hdrToneMappingCompat
            p[Keys.INTERACTION_MODE] = s.interactionMode.name
            p[Keys.VIDEO_ENHANCE_MODE] = s.videoEnhanceMode.name
            p[Keys.TMDB_API_KEY] = s.tmdbApiKey

            p[Keys.SUB_ENABLED] = s.subtitleStyle.enabled
            p[Keys.SUB_FONT_SP] = s.subtitleStyle.fontSizeSp
            p[Keys.SUB_COLOR] = s.subtitleStyle.textColorArgb
            p[Keys.SUB_BG_ALPHA] = s.subtitleStyle.bgAlpha
            p[Keys.SUB_BOTTOM_DP] = s.subtitleStyle.bottomMarginDp
            p[Keys.SUB_OUTLINE] = s.subtitleStyle.hasOutline
            p[Keys.SUB_BOLD] = s.subtitleStyle.isBold
        }
    }

    suspend fun loadLastLiveChannelId(): String? = dataStore.data.first()[Keys.LAST_LIVE_CHANNEL_ID]
    suspend fun saveLastLiveChannelId(id: String) {
        dataStore.edit { it[Keys.LAST_LIVE_CHANNEL_ID] = id }
    }

    suspend fun loadLastFmStationId(): String? = dataStore.data.first()[Keys.LAST_FM_STATION_ID]
    suspend fun saveLastFmStationId(id: String) {
        dataStore.edit { it[Keys.LAST_FM_STATION_ID] = id }
    }

    suspend fun loadChildLockPin(): String = dataStore.data.first()[Keys.CHILD_LOCK_PIN] ?: "1234"
    suspend fun saveChildLockPin(pin: String) {
        dataStore.edit { it[Keys.CHILD_LOCK_PIN] = pin }
    }

    suspend fun isMigrated(): Boolean = dataStore.data.first()[Keys.MIGRATED_FROM_PREFS] == true
    suspend fun markMigrated() {
        dataStore.edit { it[Keys.MIGRATED_FROM_PREFS] = true }
    }

    private fun mapSettings(p: Preferences): AppSettings {
        val aspect = runCatching {
            AspectMode.valueOf(p[Keys.ASPECT_MODE] ?: AspectMode.CONTAIN.name)
        }.getOrDefault(AspectMode.CONTAIN)
        val vodAspect = runCatching {
            AspectMode.valueOf(p[Keys.VOD_ASPECT_MODE] ?: AspectMode.CONTAIN.name)
        }.getOrDefault(AspectMode.CONTAIN)
        val interactionMode = runCatching {
            InteractionModePreference.valueOf(
                p[Keys.INTERACTION_MODE] ?: InteractionModePreference.AUTO.name
            )
        }.getOrDefault(InteractionModePreference.AUTO)
        val videoEnhanceMode = runCatching {
            VideoEnhanceMode.valueOf(
                p[Keys.VIDEO_ENHANCE_MODE] ?: VideoEnhanceMode.STANDARD.name
            )
        }.getOrDefault(VideoEnhanceMode.STANDARD)

        return AppSettings(
            highestQuality = p[Keys.HIGHEST_QUALITY] ?: true,
            aspectMode = aspect,
            vodAspectMode = vodAspect,
            playbackRate = p[Keys.PLAYBACK_RATE] ?: 1.0f,
            autoFailover = p[Keys.AUTO_FAILOVER] ?: true,
            autoPlayNextEpisode = p[Keys.AUTO_PLAY_NEXT] ?: true,
            autoCheckUpdate = p[Keys.AUTO_CHECK_UPDATE] ?: true,
            loudnessBalance = p[Keys.LOUDNESS_BALANCE] ?: true,
            alwaysOnClock = p[Keys.ALWAYS_ON_CLOCK] ?: true,
            subtitleStyle = SubtitleStyleSettings(
                enabled = p[Keys.SUB_ENABLED] ?: true,
                fontSizeSp = p[Keys.SUB_FONT_SP] ?: 24,
                textColorArgb = p[Keys.SUB_COLOR] ?: 0xFFFFFFFFL,
                bgAlpha = p[Keys.SUB_BG_ALPHA] ?: 0.45f,
                bottomMarginDp = p[Keys.SUB_BOTTOM_DP] ?: 48,
                hasOutline = p[Keys.SUB_OUTLINE] ?: true,
                isBold = p[Keys.SUB_BOLD] ?: true
            ),
            afrEnabled = p[Keys.AFR_ENABLED] ?: false,
            audioPassthrough = p[Keys.AUDIO_PASSTHROUGH] ?: false,
            udpxyBaseUrl = p[Keys.UDPXY_BASE_URL].orEmpty(),
            hdrToneMappingCompat = p[Keys.HDR_TONE_MAPPING_COMPAT] ?: false,
            interactionMode = interactionMode,
            videoEnhanceMode = videoEnhanceMode,
            tmdbApiKey = p[Keys.TMDB_API_KEY].orEmpty()
        )
    }
}
