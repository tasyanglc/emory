package com.example.emory.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import com.example.emory.R
import com.example.emory.data.Article
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

// Menerapkan Modal Bottom Sheet (Materi Soal FP)
// Digunakan untuk menampilkan rincian artikel rekomendasi secara elegan tanpa berpindah halaman
class ArticleBottomSheet : BottomSheetDialogFragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_article_bottom_sheet, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Mendapatkan data objek yang dikirim melalui Safe Args / Parcelable Bundle (Soal FP & Pertemuan 3)
        val article = arguments?.getParcelable<Article>("article")

        val ivImage = view.findViewById<ImageView>(R.id.ivBsArticleImage)
        val tvTitle = view.findViewById<TextView>(R.id.tvBsArticleTitle)
        val tvMood = view.findViewById<TextView>(R.id.tvBsArticleMood)
        val tvDesc = view.findViewById<TextView>(R.id.tvBsArticleDesc)
        val btnClose = view.findViewById<Button>(R.id.btnBsClose)

        if (article != null) {
            tvTitle.text = article.title
            tvDesc.text = article.description
            ivImage.setImageResource(article.imageResId)
            tvMood.text = article.moodTag.name
        }

        btnClose.setOnClickListener {
            dismiss() // Menutup modal bottom sheet
        }
    }

    companion object {
        // Method helper untuk instansiasi fragment dengan argumen data ter-parcel
        fun newInstance(article: Article): ArticleBottomSheet {
            val fragment = ArticleBottomSheet()
            val args = Bundle()
            args.putParcelable("article", article)
            fragment.arguments = args
            return fragment
        }
    }
}
