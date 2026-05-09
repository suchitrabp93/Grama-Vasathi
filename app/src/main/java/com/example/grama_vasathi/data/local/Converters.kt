package com.example.grama_vasathi.data.local

import androidx.room.TypeConverter
import com.example.grama_vasathi.domain.model.Review

class Converters {

    @TypeConverter
    fun fromStringList(value: List<String>): String {
        return value.joinToString("|||")
    }

    @TypeConverter
    fun toStringList(value: String): List<String> {
        if (value.isEmpty()) return emptyList()
        return value.split("|||")
    }

    @TypeConverter
    fun fromReviewList(value: List<Review>): String {
        return value.joinToString("^^^") { review ->
            "${review.guestName}~~${review.ratingOutOf5}~~${review.comment}~~${review.date}"
        }
    }

    @TypeConverter
    fun toReviewList(value: String): List<Review> {
        if (value.isEmpty()) return emptyList()
        return value.split("^^^").map { entry ->
            val parts = entry.split("~~")
            Review(
                guestName = parts.getOrElse(0) { "" },
                ratingOutOf5 = parts.getOrElse(1) { "0" }.toFloatOrNull() ?: 0f,
                comment = parts.getOrElse(2) { "" },
                date = parts.getOrElse(3) { "" }
            )
        }
    }
}
