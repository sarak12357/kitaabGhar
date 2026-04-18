package com.example.kitaabghar.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Book(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val author: String,
    val content: String,
    val imageResId: Int,
    val imageUrl: String?=null,
    val requiredCredits: Int,
    val genre: String
)