package com.example.newsapp.preferences

import android.content.Context
import android.content.SharedPreferences

class UserPreferences(context: Context) {
    
    companion object {
        private const val PREF_NAME = "NewsAppPreferences"
        
        // Layout styles
        const val LAYOUT_COMPACT = "compact"
        const val LAYOUT_DETAILED = "detailed"
        const val LAYOUT_CARD = "card"
        
        // Text sizes
        const val TEXT_SIZE_SMALL = "small"
        const val TEXT_SIZE_MEDIUM = "medium"
        const val TEXT_SIZE_LARGE = "large"
        
        // Preference keys
        private const val KEY_LAYOUT_STYLE = "layout_style"
        private const val KEY_SHOW_DESCRIPTION = "show_description"
        private const val KEY_SHOW_AUTHOR = "show_author"
        private const val KEY_SHOW_PUBLISHED_TIME = "show_published_time"
        private const val KEY_SHOW_SOURCE = "show_source"
        private const val KEY_COUNTRY = "country"
        private const val KEY_TEXT_SIZE = "text_size"
    }
    
    private val sharedPreferences: SharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    
    // Layout style preferences
    fun setLayoutStyle(style: String) {
        sharedPreferences.edit().putString(KEY_LAYOUT_STYLE, style).apply()
    }
    
    fun getLayoutStyle(): String {
        return sharedPreferences.getString(KEY_LAYOUT_STYLE, LAYOUT_CARD) ?: LAYOUT_CARD
    }
    
    // Display options preferences
    fun setShowDescription(show: Boolean) {
        sharedPreferences.edit().putBoolean(KEY_SHOW_DESCRIPTION, show).apply()
    }
    
    fun showDescription(): Boolean {
        return sharedPreferences.getBoolean(KEY_SHOW_DESCRIPTION, true)
    }
    
    fun setShowAuthor(show: Boolean) {
        sharedPreferences.edit().putBoolean(KEY_SHOW_AUTHOR, show).apply()
    }
    
    fun showAuthor(): Boolean {
        return sharedPreferences.getBoolean(KEY_SHOW_AUTHOR, true)
    }
    
    fun setShowPublishedTime(show: Boolean) {
        sharedPreferences.edit().putBoolean(KEY_SHOW_PUBLISHED_TIME, show).apply()
    }
    
    fun showPublishedTime(): Boolean {
        return sharedPreferences.getBoolean(KEY_SHOW_PUBLISHED_TIME, true)
    }
    
    fun setShowSource(show: Boolean) {
        sharedPreferences.edit().putBoolean(KEY_SHOW_SOURCE, show).apply()
    }
    
    fun showSource(): Boolean {
        return sharedPreferences.getBoolean(KEY_SHOW_SOURCE, true)
    }
    
    // Country preference
    fun setCountry(country: String) {
        sharedPreferences.edit().putString(KEY_COUNTRY, country).apply()
    }
    
    fun getCountry(): String {
        return sharedPreferences.getString(KEY_COUNTRY, "us") ?: "us"
    }
    
    // Text size preference
    fun setTextSize(size: String) {
        sharedPreferences.edit().putString(KEY_TEXT_SIZE, size).apply()
    }
    
    fun getTextSize(): String {
        return sharedPreferences.getString(KEY_TEXT_SIZE, TEXT_SIZE_MEDIUM) ?: TEXT_SIZE_MEDIUM
    }
    
    // Clear all preferences
    fun clearPreferences() {
        sharedPreferences.edit().clear().apply()
    }
} 