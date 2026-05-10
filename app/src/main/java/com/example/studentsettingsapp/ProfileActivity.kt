package com.example.studentsettingsapp

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate

class ProfileActivity : AppCompatActivity() {

    private lateinit var tvStudentName: TextView
    private lateinit var tvStudentId: TextView
    private lateinit var tvStudentDept: TextView
    private lateinit var tvStudentYear: TextView
    private lateinit var tvStudentLanguage: TextView
    private lateinit var tvFontSizeInfo: TextView
    private lateinit var btnBack: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        initializeViews()
        loadAndDisplaySettings()
        setupButton()
    }

    private fun initializeViews() {
        tvStudentName = findViewById(R.id.tvStudentName)
        tvStudentId = findViewById(R.id.tvStudentId)
        tvStudentDept = findViewById(R.id.tvStudentDept)
        tvStudentYear = findViewById(R.id.tvStudentYear)
        tvStudentLanguage = findViewById(R.id.tvStudentLanguage)
        tvFontSizeInfo = findViewById(R.id.tvFontSizeInfo)
        btnBack = findViewById(R.id.btnBack)
    }

    private fun loadAndDisplaySettings() {
        val sharedPref = getSharedPreferences("AppSettings", Context.MODE_PRIVATE)

        val savedLanguage = sharedPref.getString("KEY_LANGUAGE", "English") ?: "English"
        val fontSize = sharedPref.getInt("KEY_FONT_SIZE", 16)
        val savedTheme = sharedPref.getString("KEY_THEME", "light") ?: "light"

        applyTheme(savedTheme)

        tvStudentName.text = "📝 Name: John Doe"
        tvStudentId.text = "🎓 ID: 2024-001"
        tvStudentDept.text = "📚 Department: Computer Science & Engineering"
        tvStudentYear.text = "📅 Year: 3rd Year"
        tvStudentLanguage.text = "🌐 Preferred Language: $savedLanguage"
        tvFontSizeInfo.text = "🔤 Current Font Size: ${fontSize}sp"

        applyFontSize(fontSize)
    }

    private fun applyFontSize(size: Int) {
        tvStudentName.textSize = size.toFloat()
        tvStudentId.textSize = size.toFloat()
        tvStudentDept.textSize = size.toFloat()
        tvStudentYear.textSize = size.toFloat()
        tvStudentLanguage.textSize = size.toFloat()
        tvFontSizeInfo.textSize = size.toFloat()
    }

    private fun applyTheme(theme: String) {
        when (theme) {
            "light" -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            "dark" -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            "system" -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)
        }
    }

    private fun setupButton() {
        btnBack.setOnClickListener {
            finish()
        }
    }
}