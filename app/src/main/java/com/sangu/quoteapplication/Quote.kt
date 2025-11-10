package com.sangu.quoteapplication

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quotes")
data class Quote(
    @PrimaryKey val id: Int?,   // make it nullable to match DB
    val quote: String,
    val author: String
)
