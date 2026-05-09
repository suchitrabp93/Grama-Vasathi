package com.example.grama_vasathi.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bookings")
data class Booking(
    @PrimaryKey val bookingId: String = "",
    val farmStayId: String = "",
    val farmStayName: String = "",
    val checkIn: String = "",
    val checkOut: String = "",
    val adults: Int = 1,
    val children: Int = 0,
    val totalAmount: Int = 0,
    val createdAt: Long = System.currentTimeMillis()
)
