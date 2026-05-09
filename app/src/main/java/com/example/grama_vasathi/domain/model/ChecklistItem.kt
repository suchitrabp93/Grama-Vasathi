package com.example.grama_vasathi.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "checklist_items")
data class ChecklistItem(
    @PrimaryKey val id: Int,
    val step: Int,
    val labelEnglish: String,
    val isCompleted: Boolean = false
)
