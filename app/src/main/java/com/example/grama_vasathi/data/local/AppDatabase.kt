package com.example.grama_vasathi.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.grama_vasathi.domain.model.Booking
import com.example.grama_vasathi.domain.model.ChecklistItem
import com.example.grama_vasathi.domain.model.FarmStay

@Database(
    entities = [ChecklistItem::class, FarmStay::class, Booking::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun checklistDao(): ChecklistDao
    abstract fun farmStayDao(): FarmStayDao
    abstract fun bookingDao(): BookingDao
}
