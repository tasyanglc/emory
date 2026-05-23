package com.example.emory.fragments

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import androidx.viewpager2.widget.ViewPager2
import com.example.emory.R
import com.example.emory.data.Mood
import com.example.emory.data.JournalRepository
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

// Halaman Beranda (Home) dengan navigasi horizontal TabLayout + ViewPager2 (Soal FP)
class HomeFragment : Fragment(R.layout.fragment_home) {

    private var activeFilter: Mood? = Mood.STRESS // Mood Stressed aktif terpilih secara default
    private var articlesTabFragment: ArticlesTabFragment? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Sapaan dinamis personal
        val tvGreeting = view.findViewById<TextView>(R.id.tvGreeting)
        tvGreeting.text = "Good Evening,\n${JournalRepository.getUsername()}"

        // Menghubungkan TabLayout dan ViewPager2 (Materi Pertemuan 5 & Soal FP)
        val tabLayout = view.findViewById<TabLayout>(R.id.tabLayoutHome)
        val viewPager = view.findViewById<ViewPager2>(R.id.viewPagerHome)

        // Set adapter untuk ViewPager2
        val pagerAdapter = HomePagerAdapter(this)
        viewPager.adapter = pagerAdapter

        // Menggunakan TabLayoutMediator untuk menyelaraskan nama Tab dengan Halaman
        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            tab.text = when (position) {
                0 -> "Recommended"
                else -> "My Journal Logs"
            }
        }.attach()

        // Bind tombol filter mood
        val filterButtons = mapOf(
            Mood.HAPPY to Pair(view.findViewById<View>(R.id.btnFilterHappy), view.findViewById<ImageView>(R.id.ivFilterHappyBg)),
            Mood.SAD to Pair(view.findViewById<View>(R.id.btnFilterSad), view.findViewById<ImageView>(R.id.ivFilterSadBg)),
            Mood.MAD to Pair(view.findViewById<View>(R.id.btnFilterMad), view.findViewById<ImageView>(R.id.ivFilterMadBg)),
            Mood.STRESS to Pair(view.findViewById<View>(R.id.btnFilterStress), view.findViewById<ImageView>(R.id.ivFilterStressBg))
        )

        // Berikan latar lingkaran pink terpilih secara default pada mood STRESS saat awal berjalan
        filterButtons[Mood.STRESS]?.second?.setBackgroundResource(R.drawable.bg_mood_filter_selected)

        filterButtons.forEach { (mood, views) ->
            views.first.setOnClickListener {
                toggleFilter(mood, filterButtons)
            }
        }
    }

    override fun onResume() {
        super.onResume()
        // Refresh sapaan jika nama diubah di Profile
        val tvGreeting = view?.findViewById<TextView>(R.id.tvGreeting)
        tvGreeting?.text = "Good Evening,\n${JournalRepository.getUsername()}"
    }

    private fun toggleFilter(mood: Mood, filterButtons: Map<Mood, Pair<View, ImageView>>) {
        if (activeFilter == mood) {
            activeFilter = null
        } else {
            activeFilter = mood
        }

        // Perbarui visual tombol yang aktif
        filterButtons.forEach { (m, views) ->
            val bgView = views.second
            if (m == activeFilter) {
                bgView.setBackgroundResource(R.drawable.bg_mood_filter_selected)
            } else {
                bgView.setBackgroundResource(R.drawable.bg_mood_filter_unselected)
            }
        }

        // Beritahu fragment tab artikel untuk menyaring kontennya
        articlesTabFragment?.filterArticles(activeFilter)
    }

    // Adapter ViewPager2 menggunakan FragmentStateAdapter (Materi Pertemuan 5)
    inner class HomePagerAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {
        override fun getItemCount(): Int = 2

        override fun createFragment(position: Int): Fragment {
            return when (position) {
                0 -> {
                    val frag = ArticlesTabFragment()
                    articlesTabFragment = frag
                    frag
                }
                else -> LogsTabFragment()
            }
        }
    }
}