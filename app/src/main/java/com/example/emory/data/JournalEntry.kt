package com.example.emory.data

import java.util.Date

data class JournalEntry(
    val title: String,
    val story: String,
    val mood: Mood,
    val date: Date = Date()
)
