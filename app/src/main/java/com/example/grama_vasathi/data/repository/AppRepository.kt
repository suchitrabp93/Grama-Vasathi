package com.example.grama_vasathi.data.repository

import com.example.grama_vasathi.data.local.BookingDao
import com.example.grama_vasathi.data.local.ChecklistDao
import com.example.grama_vasathi.data.local.FarmStayDao
import com.example.grama_vasathi.data.local.SeedData
import com.example.grama_vasathi.domain.model.Booking
import com.example.grama_vasathi.domain.model.ChecklistItem
import com.example.grama_vasathi.domain.model.FarmStay
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppRepository @Inject constructor(
    private val checklistDao: ChecklistDao,
    private val farmStayDao: FarmStayDao,
    private val bookingDao: BookingDao
) {
    // ========== Checklist ==========

    fun getAllChecklistItems(): Flow<List<ChecklistItem>> = checklistDao.getAllItems()

    fun getChecklistByStep(step: Int): Flow<List<ChecklistItem>> = checklistDao.getItemsByStep(step)

    fun getCompletedCount(): Flow<Int> = checklistDao.getCompletedCount()

    fun getTotalCount(): Flow<Int> = checklistDao.getTotalCount()

    fun getStep4CompletedCount(): Flow<Int> = checklistDao.getStep4CompletedCount()

    suspend fun updateChecklistItem(item: ChecklistItem) = checklistDao.updateItem(item)

    suspend fun seedChecklistIfEmpty() {
        if (checklistDao.getCount() == 0) {
            checklistDao.insertAll(SeedData.checklistItems)
        }
    }

    // ========== Farm Stays ==========

    fun getAllFarmStays(): Flow<List<FarmStay>> = farmStayDao.getAllFarmStays()

    fun searchFarmStays(query: String): Flow<List<FarmStay>> = farmStayDao.searchFarmStays(query)

    suspend fun getFarmStayById(id: String): FarmStay? = farmStayDao.getFarmStayById(id)

    suspend fun seedFarmStaysIfEmpty() {
        if (farmStayDao.getCount() == 0) {
            farmStayDao.insertAll(SeedData.farmStays)
        }
    }

    suspend fun insertFarmStay(farmStay: FarmStay) = farmStayDao.insertFarmStay(farmStay)

    // ========== Bookings ==========

    fun getAllBookings(): Flow<List<Booking>> = bookingDao.getAllBookings()

    suspend fun insertBooking(booking: Booking) = bookingDao.insertBooking(booking)

    suspend fun getBookingById(id: String): Booking? = bookingDao.getBookingById(id)
}
