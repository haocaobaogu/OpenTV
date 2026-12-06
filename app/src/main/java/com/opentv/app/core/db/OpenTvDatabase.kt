package com.opentv.app.core.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        LiveChannelEntity::class,
        LiveRouteHealthEntity::class,
        EpgProgramEntity::class,
        VodProbeCacheEntity::class,
        VodSiteHealthEntity::class,
        VodWatchRecordEntity::class,
        VodFavoriteEntity::class,
        LiveFavoriteEntity::class,
        FmFavoriteEntity::class,
        SearchHistoryEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class OpenTvDatabase : RoomDatabase() {
    abstract fun liveChannelDao(): LiveChannelDao
    abstract fun liveRouteHealthDao(): LiveRouteHealthDao
    abstract fun epgProgramDao(): EpgProgramDao
    abstract fun vodProbeCacheDao(): VodProbeCacheDao
    abstract fun vodSiteHealthDao(): VodSiteHealthDao
    abstract fun vodWatchHistoryDao(): VodWatchHistoryDao
    abstract fun vodFavoriteDao(): VodFavoriteDao
    abstract fun liveFavoriteDao(): LiveFavoriteDao
    abstract fun fmFavoriteDao(): FmFavoriteDao
    abstract fun searchHistoryDao(): SearchHistoryDao

    companion object {
        @Volatile
        private var INSTANCE: OpenTvDatabase? = null

        fun getInstance(context: Context): OpenTvDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    OpenTvDatabase::class.java,
                    "opentv_core.db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
