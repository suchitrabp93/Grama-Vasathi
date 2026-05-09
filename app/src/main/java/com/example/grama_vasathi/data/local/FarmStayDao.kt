package com.example.grama_vasathi.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.grama_vasathi.domain.model.FarmStay
import kotlinx.coroutines.flow.Flow

@Dao
interface FarmStayDao {

    @Query("SELECT * FROM farm_stays ORDER BY readinessScore DESC")
    fun getAllFarmStays(): Flow<List<FarmStay>>

    @Query("SELECT * FROM farm_stays WHERE id = :id")
    suspend fun getFarmStayById(id: String): FarmStay?

    @Query("""
        SELECT * FROM farm_stays
        WHERE (name LIKE '%' || :query || '%' OR district LIKE '%' || :query || '%')
        ORDER BY readinessScore DESC
    """)
    fun searchFarmStays(query: String): Flow<List<FarmStay>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(farmStays: List<FarmStay>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFarmStay(farmStay: FarmStay)

    @Query("SELECT COUNT(*) FROM farm_stays")
    suspend fun getCount(): Int
}
