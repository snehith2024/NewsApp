package com.example.newsapp.ui

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.newsapp.R
import com.example.newsapp.databinding.ActivityMainBinding
import com.example.newsapp.model.Article
import com.example.newsapp.network.ApiClient
import com.example.newsapp.network.NewsApiService
import com.example.newsapp.preferences.UserPreferences
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: NewsAdapter
    private lateinit var userPreferences: UserPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        userPreferences = UserPreferences(this)
        
        // Set up toolbar
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(false)
        
        setupRecyclerView()
        setupSwipeRefresh()
        setupRetryButton()
        
        // Delay the API call to prevent immediate crash
        binding.root.post {
            fetchNews()
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_refresh -> {
                fetchNews()
                true
            }
            R.id.action_settings -> {
                SettingsActivity.start(this)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onResume() {
        super.onResume()
        // Refresh the layout if preferences changed
        setupRecyclerView()
        // Also refresh the news to get latest content
        fetchNews()
    }

    private fun setupRecyclerView() {
        adapter = NewsAdapter(
            onItemClick = { article ->
                val intent = Intent(this, NewsDetailActivity::class.java)
                intent.putExtra("article", article)
                startActivity(intent)
            },
            userPreferences = userPreferences
        )
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    private fun setupSwipeRefresh() {
        binding.swipeRefresh.setOnRefreshListener {
            fetchNews()
        }
    }

    private fun setupRetryButton() {
        binding.retryButton.setOnClickListener {
            fetchNews()
        }
    }

    private fun showLoading() {
        binding.loadingLayout.visibility = View.VISIBLE
        binding.recyclerView.visibility = View.GONE
        binding.errorLayout.visibility = View.GONE
        binding.emptyLayout.visibility = View.GONE
    }

    private fun showContent() {
        binding.loadingLayout.visibility = View.GONE
        binding.recyclerView.visibility = View.VISIBLE
        binding.errorLayout.visibility = View.GONE
        binding.emptyLayout.visibility = View.GONE
    }

    private fun showError(message: String = "Something went wrong") {
        binding.loadingLayout.visibility = View.GONE
        binding.recyclerView.visibility = View.GONE
        binding.errorLayout.visibility = View.VISIBLE
        binding.emptyLayout.visibility = View.GONE
    }

    private fun showEmpty() {
        binding.loadingLayout.visibility = View.GONE
        binding.recyclerView.visibility = View.GONE
        binding.errorLayout.visibility = View.GONE
        binding.emptyLayout.visibility = View.VISIBLE
    }

    private fun fetchNews() {
        showLoading()

        lifecycleScope.launch {
            try {
                val country = userPreferences.getCountry()
                val response = withContext(Dispatchers.IO) {
                    ApiClient.newsApiService.getTopHeadlines(country, ApiClient.API_KEY)
                }
                
                if (response.status == "ok" && !response.articles.isNullOrEmpty()) {
                    adapter.submitList(response.articles)
                    showContent()
                } else {
                    showEmpty()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                showError(e.message ?: "Network error occurred")
            } finally {
                binding.swipeRefresh.isRefreshing = false
            }
        }
    }
} 