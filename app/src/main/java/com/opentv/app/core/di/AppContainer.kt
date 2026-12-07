package com.opentv.app.core.di

import android.content.Context
import com.opentv.app.core.db.OpenTvDatabase
import com.opentv.app.core.db.SettingsDataStore
import com.opentv.app.core.drama.DramaRepository
import com.opentv.app.core.epg.EpgRepository
import com.opentv.app.core.live.LiveRouteRacer
import com.opentv.app.data.OpenTvRepository

class AppContainer(context: Context) {
    val appContext: Context = context.applicationContext
    val database: OpenTvDatabase by lazy { OpenTvDatabase.getInstance(appContext) }
    val settingsStore: SettingsDataStore by lazy { SettingsDataStore(appContext) }
    val repository: OpenTvRepository by lazy { OpenTvRepository(appContext, database, settingsStore) }
    val liveRouteRacer: LiveRouteRacer by lazy { LiveRouteRacer(database.liveRouteHealthDao()) }
    val epgRepository: EpgRepository by lazy { EpgRepository(appContext, database.epgProgramDao()) }
    val dramaRepository: DramaRepository by lazy { DramaRepository(appContext) }
}
