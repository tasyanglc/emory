package com.example.emory.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.emory.R
import com.example.emory.data.JournalRepository
import com.example.emory.adapter.LogAdapter

// Tab Fragment untuk menampilkan riwayat tulisan jurnal pengguna
class LogsTabFragment : Fragment() {

    private lateinit var rvLogs: RecyclerView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_tab_logs, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        rvLogs = view.findViewById(R.id.rvLogs)
        rvLogs.layoutManager = LinearLayoutManager(requireContext())

        updateLogsList()
    }

    override fun onResume() {
        super.onResume()
        updateLogsList() // Refresh ketika fragment aktif
    }

    private fun updateLogsList() {
        if (::rvLogs.isInitialized) {
            val logs = JournalRepository.getEntries()
            rvLogs.adapter = LogAdapter(logs)
        }
    }
}
