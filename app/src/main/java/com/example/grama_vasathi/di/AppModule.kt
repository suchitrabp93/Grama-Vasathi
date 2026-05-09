package com.example.grama_vasathi.di

import android.content.Context
import androidx.room.Room
import com.example.grama_vasathi.data.local.AppDatabase
import com.example.grama_vasathi.data.local.BookingDao
import com.example.grama_vasathi.data.local.ChecklistDao
import com.example.grama_vasathi.data.local.FarmStayDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "grama_vasathi_db"
        ).fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    fun provideChecklistDao(db: AppDatabase): ChecklistDao = db.checklistDao()

    @Provides
    fun provideFarmStayDao(db: AppDatabase): FarmStayDao = db.farmStayDao()

    @Provides
    fun provideBookingDao(db: AppDatabase): BookingDao = db.bookingDao()
}
