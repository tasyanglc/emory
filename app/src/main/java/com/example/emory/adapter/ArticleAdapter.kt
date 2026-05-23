package com.example.emory.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.emory.R
import com.example.emory.data.Article

// Menerapkan RecyclerView dan Adapter (Materi Pertemuan 3)
// Konstruktor adapter menerima daftar artikel dan lambda callback untuk menangani klik item
class ArticleAdapter(
    private val articles: List<Article>,
    private val onItemClick: (Article) -> Unit
) : RecyclerView.Adapter<ArticleAdapter.ArticleViewHolder>() {

    class ArticleViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgThumbnail: ImageView = view.findViewById(R.id.imgArticle)
        val tvTitle: TextView = view.findViewById(R.id.tvArticleTitle)
        val tvDesc: TextView = view.findViewById(R.id.tvArticleDesc)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ArticleViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_article, parent, false)
        return ArticleViewHolder(view)
    }

    override fun onBindViewHolder(holder: ArticleViewHolder, position: Int) {
        val article = articles[position]

        // Menerapkan Destructuring Declarations (Materi Pertemuan 2)
        // Membongkar atribut objek secara langsung menjadi variabel terpisah agar mudah dibaca
        val (_, title, description, imageResId, _) = article

        holder.tvTitle.text = title
        holder.tvDesc.text = description
        holder.imgThumbnail.setImageResource(imageResId)

        // Menerapkan Clickable Adapter (Materi Pertemuan 3)
        // Meneruskan klik item ke callback luar (di dalam fragment)
        holder.itemView.setOnClickListener {
            onItemClick(article)
        }
    }

    override fun getItemCount() = articles.size
}