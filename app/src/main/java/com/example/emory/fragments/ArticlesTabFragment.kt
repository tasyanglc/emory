package com.example.emory.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.emory.R
import com.example.emory.data.Article
import com.example.emory.data.Mood
import com.example.emory.adapter.ArticleAdapter

// Tab Fragment untuk menampilkan artikel-artikel rekomendasi
class ArticlesTabFragment : Fragment() {

    private lateinit var rvArticles: RecyclerView
    private lateinit var allArticles: List<Article>
    private var currentMoodFilter: Mood? = Mood.STRESS // Pre-selected stress

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_tab_articles, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        rvArticles = view.findViewById(R.id.rvArticles)
        rvArticles.layoutManager = LinearLayoutManager(requireContext())

        // Initializing mock articles list dengan mood tag
        allArticles = listOf(
            Article(
                1, 
                "5 Small Things That Make Your Day Better", 
                "Recognizing your little achievements helps build confidence and keeps your positive energy growing.", 
                R.drawable.ic_placeholder_article_1, 
                Mood.HAPPY
            ),
            Article(
                2, 
                "Take a Deep Breath — Seriously", 
                "Even one minute of slow breathing can help your body calm down and reduce overwhelming thoughts.", 
                R.drawable.ic_placeholder_article_2, 
                Mood.CALM
            ),
            Article(
                3, 
                "Why Celebrating Small Wins Matters", 
                "Resting is productive too. Give yourself permission to celebrate minor achievements.", 
                R.drawable.ic_image_placeholder, 
                Mood.HAPPY
            ),
            Article(
                4, 
                "Dealing with Stressful Days", 
                "When things get intense, stepping back and writing down your thoughts can bring clarity.", 
                R.drawable.ic_image_placeholder, 
                Mood.STRESS
            ),
            Article(
                5, 
                "Understanding Sadness", 
                "Sadness is a natural human emotion. Allow yourself to feel and process it without guilt.", 
                R.drawable.ic_image_placeholder, 
                Mood.SAD
            ),
            Article(
                6, 
                "Managing Anger in a Healthy Way", 
                "Taking a walk, counting to ten, or journaling can help process intense anger.", 
                R.drawable.ic_image_placeholder, 
                Mood.MAD
            ),
            Article(
                7, 
                "You Don't Need to Fix Everything Today", 
                "Resting is productive too. Give yourself permission to relax and take a break today.", 
                R.drawable.ic_image_placeholder, 
                Mood.STRESS
            )
        )

        updateList()
    }

    // Fungsi sederhana untuk memfilter daftar artikel rekomendasi
    fun filterArticles(mood: Mood?) {
        currentMoodFilter = mood
        if (::rvArticles.isInitialized) {
            updateList()
        }
    }

    private fun updateList() {
        val filteredList = if (currentMoodFilter == null) {
            allArticles
        } else {
            allArticles.filter { it.moodTag == currentMoodFilter }
        }

        // Memasang Adapter dengan click handler yang membuka Modal Bottom Sheet (Soal FP)
        rvArticles.adapter = ArticleAdapter(filteredList) { clickedArticle ->
            val bottomSheet = ArticleBottomSheet.newInstance(clickedArticle)
            bottomSheet.show(parentFragmentManager, "ArticleBottomSheet")
        }
    }
}
