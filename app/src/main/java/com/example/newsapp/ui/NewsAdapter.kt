package com.example.newsapp.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.newsapp.databinding.ItemNewsBinding
import com.example.newsapp.databinding.ItemNewsCompactBinding
import com.example.newsapp.databinding.ItemNewsDetailedBinding
import com.example.newsapp.model.Article
import com.example.newsapp.preferences.UserPreferences
import com.squareup.picasso.Picasso
import java.text.SimpleDateFormat
import java.util.*

class NewsAdapter(
    private val onItemClick: (Article) -> Unit,
    private val userPreferences: UserPreferences
) : ListAdapter<Article, RecyclerView.ViewHolder>(NewsDiffCallback()) {

    companion object {
        private const val VIEW_TYPE_COMPACT = 0
        private const val VIEW_TYPE_DETAILED = 1
        private const val VIEW_TYPE_CARD = 2
    }

    override fun getItemViewType(position: Int): Int {
        return when (userPreferences.getLayoutStyle()) {
            UserPreferences.LAYOUT_COMPACT -> VIEW_TYPE_COMPACT
            UserPreferences.LAYOUT_DETAILED -> VIEW_TYPE_DETAILED
            else -> VIEW_TYPE_CARD
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when (viewType) {
            VIEW_TYPE_COMPACT -> {
                val binding = ItemNewsCompactBinding.inflate(LayoutInflater.from(parent.context), parent, false)
                CompactViewHolder(binding)
            }
            VIEW_TYPE_DETAILED -> {
                val binding = ItemNewsDetailedBinding.inflate(LayoutInflater.from(parent.context), parent, false)
                DetailedViewHolder(binding)
            }
            else -> {
                val binding = ItemNewsBinding.inflate(LayoutInflater.from(parent.context), parent, false)
                CardViewHolder(binding)
            }
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val article = getItem(position)
        when (holder) {
            is CompactViewHolder -> holder.bind(article)
            is DetailedViewHolder -> holder.bind(article)
            is CardViewHolder -> holder.bind(article)
        }
    }

    private fun applyTextSize(textView: android.widget.TextView) {
        val textSize = when (userPreferences.getTextSize()) {
            UserPreferences.TEXT_SIZE_SMALL -> 12f
            UserPreferences.TEXT_SIZE_LARGE -> 18f
            else -> 16f // Medium is default
        }
        textView.textSize = textSize
    }

    // Compact ViewHolder
    inner class CompactViewHolder(private val binding: ItemNewsCompactBinding) : RecyclerView.ViewHolder(binding.root) {
        init {
            binding.root.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onItemClick(getItem(position))
                }
            }
        }

        fun bind(article: Article) {
            binding.article = article
            
            // Apply text size preferences
            applyTextSize(binding.title)
            applyTextSize(binding.source)
            applyTextSize(binding.time)
            
            // Load image with Picasso
            if (!article.urlToImage.isNullOrEmpty()) {
                Picasso.get()
                    .load(article.urlToImage)
                    .fit()
                    .centerCrop()
                    .into(binding.thumb)
            }
            
            // Format the published time
            if (userPreferences.showPublishedTime()) {
                formatAndSetTime(binding.time, article.publishedAt)
            } else {
                binding.time.visibility = View.GONE
            }
            
            // Show/hide source
            if (userPreferences.showSource()) {
                binding.source.visibility = View.VISIBLE
            } else {
                binding.source.visibility = View.GONE
            }
        }
    }

    // Detailed ViewHolder
    inner class DetailedViewHolder(private val binding: ItemNewsDetailedBinding) : RecyclerView.ViewHolder(binding.root) {
        init {
            binding.root.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onItemClick(getItem(position))
                }
            }
        }

        fun bind(article: Article) {
            binding.article = article
            
            // Apply text size preferences
            applyTextSize(binding.title)
            applyTextSize(binding.description)
            applyTextSize(binding.authorText)
            applyTextSize(binding.source)
            applyTextSize(binding.time)
            
            // Load image with Picasso
            if (!article.urlToImage.isNullOrEmpty()) {
                Picasso.get()
                    .load(article.urlToImage)
                    .fit()
                    .centerCrop()
                    .into(binding.thumb)
            }
            
            // Show/hide description
            if (userPreferences.showDescription() && !article.description.isNullOrEmpty()) {
                binding.description.visibility = View.VISIBLE
            } else {
                binding.description.visibility = View.GONE
            }
            
            // Show/hide author
            if (userPreferences.showAuthor() && !article.author.isNullOrEmpty()) {
                binding.author.visibility = View.VISIBLE
            } else {
                binding.author.visibility = View.GONE
            }
            
            // Show/hide published time
            if (userPreferences.showPublishedTime()) {
                binding.time.visibility = View.VISIBLE
                formatAndSetTime(binding.time, article.publishedAt)
            } else {
                binding.time.visibility = View.GONE
            }
            
            // Show/hide source
            if (userPreferences.showSource()) {
                binding.source.visibility = View.VISIBLE
            } else {
                binding.source.visibility = View.GONE
            }
        }
    }

    // Card ViewHolder (original layout)
    inner class CardViewHolder(private val binding: ItemNewsBinding) : RecyclerView.ViewHolder(binding.root) {
        init {
            binding.root.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onItemClick(getItem(position))
                }
            }
        }

        fun bind(article: Article) {
            binding.article = article
            
            // Apply text size preferences
            applyTextSize(binding.title)
            applyTextSize(binding.description)
            applyTextSize(binding.source)
            applyTextSize(binding.time)
            
            // Load image with Picasso
            if (!article.urlToImage.isNullOrEmpty()) {
                Picasso.get()
                    .load(article.urlToImage)
                    .fit()
                    .centerCrop()
                    .into(binding.thumb)
            }
            
            // Show/hide description
            if (userPreferences.showDescription() && !article.description.isNullOrEmpty()) {
                binding.description.visibility = View.VISIBLE
            } else {
                binding.description.visibility = View.GONE
            }
            
            // Show/hide published time
            if (userPreferences.showPublishedTime()) {
                binding.time.visibility = View.VISIBLE
                formatAndSetTime(binding.time, article.publishedAt)
            } else {
                binding.time.visibility = View.GONE
            }
            
            // Show/hide source
            if (userPreferences.showSource()) {
                binding.source.visibility = View.VISIBLE
            } else {
                binding.source.visibility = View.GONE
            }
        }
    }

    private fun formatAndSetTime(timeView: android.widget.TextView, publishedAt: String?) {
        publishedAt?.let { publishedAt ->
            try {
                val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault())
                val date = inputFormat.parse(publishedAt)
                date?.let {
                    val now = Date()
                    val diffInMillis = now.time - it.time
                    val diffInHours = diffInMillis / (1000 * 60 * 60)
                    
                    val timeText = when {
                        diffInHours < 1 -> "Just now"
                        diffInHours < 24 -> "$diffInHours hours ago"
                        else -> {
                            val diffInDays = diffInHours / 24
                            "$diffInDays days ago"
                        }
                    }
                    timeView.text = timeText
                }
            } catch (e: Exception) {
                timeView.text = "Unknown time"
            }
        }
    }

    private class NewsDiffCallback : DiffUtil.ItemCallback<Article>() {
        override fun areItemsTheSame(oldItem: Article, newItem: Article): Boolean {
            return oldItem.url == newItem.url
        }

        override fun areContentsTheSame(oldItem: Article, newItem: Article): Boolean {
            return oldItem == newItem
        }
    }
} 