package com.example.grama_vasathi.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.grama_vasathi.domain.model.ChecklistItem
import kotlinx.coroutines.flow.Flow

@Dao
interface ChecklistDao {

    @Query("SELECT * FROM checklist_items ORDER BY step, id")
    fun getAllItems(): Flow<List<ChecklistItem>>

    @Query("SELECT * FROM checklist_items WHERE step = :step ORDER BY id")
    fun getItemsByStep(step: Int): Flow<List<ChecklistItem>>

    @Query("SELECT COUNT(*) FROM checklist_items WHERE isCompleted = 1")
    fun getCompletedCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM checklist_items")
    fun getTotalCount(): Flow<Int>

    @Update
    suspend fun updateItem(item: ChecklistItem)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<ChecklistItem>)

    @Query("SELECT COUNT(*) FROM checklist_items")
    suspend fun getCount(): Int

    @Query("SELECT COUNT(*) FROM checklist_items WHERE step = 4 AND isCompleted = 1")
    fun getStep4CompletedCount(): Flow<Int>
}
