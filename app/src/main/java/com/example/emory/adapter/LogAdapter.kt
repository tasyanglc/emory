package com.example.emory.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.emory.R
import com.example.emory.data.JournalEntry

// Adapter sederhana untuk menampilkan riwayat jurnal refleksi pengguna
class LogAdapter(private val logs: List<JournalEntry>) :
    RecyclerView.Adapter<LogAdapter.LogViewHolder>() {

    class LogViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvLogTitle: TextView = view.findViewById(R.id.tvLogTitle)
        val tvLogMood: TextView = view.findViewById(R.id.tvLogMood)
        val tvLogStory: TextView = view.findViewById(R.id.tvLogStory)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LogViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_log, parent, false)
        return LogViewHolder(view)
    }

    override fun onBindViewHolder(holder: LogViewHolder, position: Int) {
        val log = logs[position]
        holder.tvLogTitle.text = log.title
        holder.tvLogMood.text = log.mood.name
        holder.tvLogStory.text = log.story
    }

    override fun getItemCount(): Int = logs.size
}
