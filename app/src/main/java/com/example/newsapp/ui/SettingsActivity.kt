package com.example.newsapp.ui

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.newsapp.R
import com.example.newsapp.databinding.ActivitySettingsBinding
import com.example.newsapp.preferences.UserPreferences

class SettingsActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySettingsBinding
    private lateinit var userPreferences: UserPreferences

    companion object {
        fun start(context: Context) {
            val intent = Intent(context, SettingsActivity::class.java)
            context.startActivity(intent)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        userPreferences = UserPreferences(this)
        setupToolbar()
        setupCountrySpinner()
        loadCurrentPreferences()
        setupSaveButton()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(false)
        
        binding.toolbar.setNavigationOnClickListener {
            onBackPressed()
        }
    }

    private fun setupCountrySpinner() {
        val countries = arrayOf(
            "United States (US)",
            "United Kingdom (GB)",
            "India (IN)",
            "Canada (CA)",
            "Australia (AU)",
            "Germany (DE)",
            "France (FR)",
            "Japan (JP)",
            "Brazil (BR)",
            "South Africa (ZA)"
        )
        
        val countryCodes = arrayOf("us", "gb", "in", "ca", "au", "de", "fr", "jp", "br", "za")
        
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, countries)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.countrySpinner.adapter = adapter
        
        // Set current selection
        val currentCountry = userPreferences.getCountry()
        val index = countryCodes.indexOf(currentCountry)
        if (index != -1) {
            binding.countrySpinner.setSelection(index)
        }
    }

    private fun loadCurrentPreferences() {
        // Load layout style
        when (userPreferences.getLayoutStyle()) {
            UserPreferences.LAYOUT_COMPACT -> binding.compactLayout.isChecked = true
            UserPreferences.LAYOUT_DETAILED -> binding.detailedLayout.isChecked = true
            UserPreferences.LAYOUT_CARD -> binding.cardLayout.isChecked = true
        }

        // Load display options
        binding.showDescription.isChecked = userPreferences.showDescription()
        binding.showAuthor.isChecked = userPreferences.showAuthor()
        binding.showPublishedTime.isChecked = userPreferences.showPublishedTime()
        binding.showSource.isChecked = userPreferences.showSource()

        // Load text size preference
        when (userPreferences.getTextSize()) {
            UserPreferences.TEXT_SIZE_SMALL -> binding.smallText.isChecked = true
            UserPreferences.TEXT_SIZE_MEDIUM -> binding.mediumText.isChecked = true
            UserPreferences.TEXT_SIZE_LARGE -> binding.largeText.isChecked = true
        }
    }

    private fun setupSaveButton() {
        binding.saveButton.setOnClickListener {
            savePreferences()
        }
    }

    private fun savePreferences() {
        // Save layout style
        val layoutStyle = when {
            binding.compactLayout.isChecked -> UserPreferences.LAYOUT_COMPACT
            binding.detailedLayout.isChecked -> UserPreferences.LAYOUT_DETAILED
            binding.cardLayout.isChecked -> UserPreferences.LAYOUT_CARD
            else -> UserPreferences.LAYOUT_CARD
        }
        userPreferences.setLayoutStyle(layoutStyle)

        // Save display options
        userPreferences.setShowDescription(binding.showDescription.isChecked)
        userPreferences.setShowAuthor(binding.showAuthor.isChecked)
        userPreferences.setShowPublishedTime(binding.showPublishedTime.isChecked)
        userPreferences.setShowSource(binding.showSource.isChecked)

        // Save text size
        val textSize = when {
            binding.smallText.isChecked -> UserPreferences.TEXT_SIZE_SMALL
            binding.mediumText.isChecked -> UserPreferences.TEXT_SIZE_MEDIUM
            binding.largeText.isChecked -> UserPreferences.TEXT_SIZE_LARGE
            else -> UserPreferences.TEXT_SIZE_MEDIUM
        }
        userPreferences.setTextSize(textSize)

        // Save country
        val countryCodes = arrayOf("us", "gb", "in", "ca", "au", "de", "fr", "jp", "br", "za")
        val selectedCountry = countryCodes[binding.countrySpinner.selectedItemPosition]
        userPreferences.setCountry(selectedCountry)

        Toast.makeText(this, "Preferences saved successfully!", Toast.LENGTH_SHORT).show()
        finish()
    }
} 