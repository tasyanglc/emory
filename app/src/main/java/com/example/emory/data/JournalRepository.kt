package com.example.emory.data

import java.util.Date

object JournalRepository {
    private val entries = mutableListOf<JournalEntry>(
        JournalEntry("Peaceful Morning", "Took a moment to breathe and enjoy a hot cup of chamomile tea.", Mood.CALM),
        JournalEntry("Accomplished a task", "Fixed the compilation errors and set up dynamic features successfully!", Mood.HAPPY)
    )
    
    private var username = "Tasya"

    fun getUsername(): String = username

    fun setUsername(name: String) {
        username = name
    }

    fun addEntry(title: String, story: String, mood: Mood) {
        entries.add(JournalEntry(title, story, mood))
    }

    fun getEntries(): List<JournalEntry> = entries

    fun getStreak(): Int {
        if (entries.isEmpty()) return 0
        // Sederhana: mengembalikan jumlah entri + 2 agar streak awal bernilai 4
        return entries.size + 2
    }

    fun getDominantMood(): String {
        if (entries.isEmpty()) return "None"
        val moodCounts = entries.groupBy { it.mood }
        val dominant = moodCounts.maxByOrNull { it.value.size }?.key ?: Mood.CALM
        return dominant.name.lowercase().replaceFirstChar { it.uppercase() }
    }
}
