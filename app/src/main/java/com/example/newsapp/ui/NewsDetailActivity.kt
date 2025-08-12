package com.example.newsapp.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.newsapp.databinding.ActivityDetailBinding
import com.example.newsapp.model.Article
import com.squareup.picasso.Picasso

class NewsDetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        loadArticle()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "News Detail"
        
        binding.toolbar.setNavigationOnClickListener {
            onBackPressed()
        }
    }

    private fun loadArticle() {
        val article = intent.getParcelableExtra<Article>("article")
        article?.let {
            binding.article = it
            
            // Load image with Picasso
            if (!it.urlToImage.isNullOrEmpty()) {
                Picasso.get()
                    .load(it.urlToImage)
                    .fit()
                    .centerCrop()
                    .into(binding.image)
            }
            
            // Set up read more button
            binding.readMoreButton.setOnClickListener {
                // Open the article URL in browser
                // You can implement this using Intent.ACTION_VIEW
            }
        }
    }
} 