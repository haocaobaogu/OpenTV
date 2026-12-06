package com.opentv.app.core.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction

@Dao
interface LiveChannelDao {
    @Query("SELECT * FROM live_channels ORDER BY number ASC")
    suspend fun getAll(): List<LiveChannelEntity>

    @Query("SELECT * FROM live_channels WHERE name LIKE '%' || :q || '%' OR pinyinInitials LIKE '%' || :qLower || '%' ORDER BY number ASC LIMIT :limit")
    suspend fun search(q: String, qLower: String, limit: Int = 40): List<LiveChannelEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<LiveChannelEntity>)

    @Query("DELETE FROM live_channels")
    suspend fun clearAll()

    @Transaction
    suspend fun replaceAll(items: List<LiveChannelEntity>) {
        clearAll()
        if (items.isNotEmpty()) insertAll(items)
    }
}

@Dao
interface LiveRouteHealthDao {
    @Query("SELECT * FROM live_route_health WHERE channelId = :channelId")
    suspend fun getForChannel(channelId: String): List<LiveRouteHealthEntity>

    @Query("SELECT * FROM live_route_health WHERE urlHash = :urlHash LIMIT 1")
    suspend fun getByHash(urlHash: String): LiveRouteHealthEntity?

    @Query("SELECT * FROM live_route_health")
    suspend fun getAll(): List<LiveRouteHealthEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: LiveRouteHealthEntity)
}

@Dao
interface EpgProgramDao {
    @Query("SELECT * FROM epg_programs WHERE channelKey = :channelKey AND startMs <= :nowMs AND endMs > :nowMs ORDER BY startMs DESC LIMIT 1")
    suspend fun getCurrentProgram(channelKey: String, nowMs: Long): EpgProgramEntity?

    @Query("SELECT * FROM epg_programs WHERE channelKey = :channelKey AND startMs > :nowMs ORDER BY startMs ASC LIMIT 1")
    suspend fun getNextProgram(channelKey: String, nowMs: Long): EpgProgramEntity?

    @Query("SELECT * FROM epg_programs WHERE channelKey = :channelKey AND endMs >= :fromMs ORDER BY startMs ASC LIMIT :limit")
    suspend fun getSchedule(channelKey: String, fromMs: Long, limit: Int = 24): List<EpgProgramEntity>

    @Query("SELECT COUNT(*) FROM epg_programs")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(programs: List<EpgProgramEntity>)

    @Query("DELETE FROM epg_programs")
    suspend fun clearAll()

    @Transaction
    suspend fun replaceAll(programs: List<EpgProgramEntity>) {
        clearAll()
        if (programs.isNotEmpty()) insertAll(programs)
    }
}

@Dao
interface VodProbeCacheDao {
    @Query("SELECT * FROM vod_probe_cache WHERE urlHash = :urlHash LIMIT 1")
    suspend fun get(urlHash: String): VodProbeCacheEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun put(entity: VodProbeCacheEntity)

    @Query("DELETE FROM vod_probe_cache WHERE probedAtMs < :olderThanMs")
    suspend fun pruneExpired(olderThanMs: Long)
}

@Dao
interface VodSiteHealthDao {
    @Query("SELECT * FROM vod_site_health")
    suspend fun getAll(): List<VodSiteHealthEntity>

    @Query("SELECT * FROM vod_site_health WHERE siteId = :siteId LIMIT 1")
    suspend fun get(siteId: String): VodSiteHealthEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: VodSiteHealthEntity)
}

@Dao
interface VodWatchHistoryDao {
    @Query("SELECT * FROM vod_watch_history ORDER BY updatedAt DESC LIMIT 80")
    suspend fun getAll(): List<VodWatchRecordEntity>

    @Query("SELECT * FROM vod_watch_history WHERE itemId = :itemId LIMIT 1")
    suspend fun get(itemId: String): VodWatchRecordEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: VodWatchRecordEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<VodWatchRecordEntity>)

    @Query("DELETE FROM vod_watch_history")
    suspend fun clearAll()
}

@Dao
interface VodFavoriteDao {
    @Query("SELECT * FROM vod_favorites ORDER BY savedAt DESC")
    suspend fun getAll(): List<VodFavoriteEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: VodFavoriteEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<VodFavoriteEntity>)

    @Query("DELETE FROM vod_favorites WHERE itemId = :itemId")
    suspend fun deleteById(itemId: String)

    @Query("DELETE FROM vod_favorites")
    suspend fun clearAll()
}

@Dao
interface LiveFavoriteDao {
    @Query("SELECT channelId FROM live_favorites ORDER BY savedAt DESC")
    suspend fun getAllIds(): List<String>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<LiveFavoriteEntity>)

    @Query("DELETE FROM live_favorites")
    suspend fun clearAll()

    @Transaction
    suspend fun replaceAll(ids: Set<String>) {
        clearAll()
        if (ids.isNotEmpty()) {
            insertAll(ids.map { LiveFavoriteEntity(it) })
        }
    }
}

@Dao
interface FmFavoriteDao {
    @Query("SELECT stationId FROM fm_favorites ORDER BY savedAt DESC")
    suspend fun getAllIds(): List<String>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<FmFavoriteEntity>)

    @Query("DELETE FROM fm_favorites")
    suspend fun clearAll()

    @Transaction
    suspend fun replaceAll(ids: Set<String>) {
        clearAll()
        if (ids.isNotEmpty()) {
            insertAll(ids.map { FmFavoriteEntity(it) })
        }
    }
}

@Dao
interface SearchHistoryDao {
    @Query("SELECT keyword FROM search_history ORDER BY searchedAt DESC LIMIT 16")
    suspend fun getAll(): List<String>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(item: SearchHistoryEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<SearchHistoryEntity>)

    @Query("DELETE FROM search_history WHERE keyword = :keyword")
    suspend fun delete(keyword: String)

    @Query("DELETE FROM search_history")
    suspend fun clearAll()
}
