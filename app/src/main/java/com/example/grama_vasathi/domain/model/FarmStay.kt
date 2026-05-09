package com.example.grama_vasathi.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.example.grama_vasathi.data.local.Converters

@Entity(tableName = "farm_stays")
@TypeConverters(Converters::class)
data class FarmStay(
    @PrimaryKey val id: String = "",
    val name: String = "",
    val district: String = "",
    val village: String = "",
    val hostName: String = "",
    val readinessScore: Int = 0,
    val nightlyRate: Int = 0,
    val activities: List<String> = emptyList(),
    val imageUrls: List<String> = emptyList(),
    val about: String = "",
    val amenities: List<String> = emptyList(),
    val reviews: List<Review> = emptyList()
)

data class Review(
    val guestName: String = "",
    val ratingOutOf5: Float = 0f,
    val comment: String = "",
    val date: String = ""
)
