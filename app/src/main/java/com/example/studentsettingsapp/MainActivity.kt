package com.example.studentsettingsapp

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.appcompat.widget.SwitchCompat

class MainActivity : AppCompatActivity() {

    private lateinit var radioGroupTheme: RadioGroup
    private lateinit var rbLight: RadioButton
    private lateinit var rbDark: RadioButton
    private lateinit var rbSystem: RadioButton
    private lateinit var switchNotifications: SwitchCompat
    private lateinit var spinnerLanguage: Spinner
    private lateinit var seekBarFont: SeekBar
    private lateinit var tvFontPreview: TextView
    private lateinit var tvFontValue: TextView
    private lateinit var btnSave: Button
    private lateinit var btnReset: Button
    private lateinit var btnGoToProfile: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initializeViews()
        setupSeekBarListener()
        loadSettings()
        setupButtons()
    }

    private fun initializeViews() {
        radioGroupTheme = findViewById(R.id.radioGroupTheme)
        rbLight = findViewById(R.id.rbLight)
        rbDark = findViewById(R.id.rbDark)
        rbSystem = findViewById(R.id.rbSystem)
        switchNotifications = findViewById(R.id.switchNotifications)
        spinnerLanguage = findViewById(R.id.spinnerLanguage)
        seekBarFont = findViewById(R.id.seekBarFont)
        tvFontPreview = findViewById(R.id.tvFontPreview)
        tvFontValue = findViewById(R.id.tvFontValue)
        btnSave = findViewById(R.id.btnSave)
        btnReset = findViewById(R.id.btnReset)
        btnGoToProfile = findViewById(R.id.btnGoToProfile)
    }

    private fun setupSeekBarListener() {
        seekBarFont.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                val fontSize = progress + 12
                tvFontPreview.textSize = fontSize.toFloat()
                tvFontValue.text = "Current size: ${fontSize}sp"
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })
    }

    private fun loadSettings() {
        val sharedPref = getSharedPreferences("AppSettings", Context.MODE_PRIVATE)

        val savedTheme = sharedPref.getString("KEY_THEME", "light") ?: "light"
        when (savedTheme) {
            "light" -> rbLight.isChecked = true
            "dark" -> rbDark.isChecked = true
            "system" -> rbSystem.isChecked = true
        }

        switchNotifications.isChecked = sharedPref.getBoolean("KEY_NOTIFICATIONS", true)

        val savedLanguage = sharedPref.getString("KEY_LANGUAGE", "English") ?: "English"
        val adapter = spinnerLanguage.adapter
        for (i in 0 until adapter.count) {
            if (adapter.getItem(i) == savedLanguage) {
                spinnerLanguage.setSelection(i)
                break
            }
        }

        val fontSize = sharedPref.getInt("KEY_FONT_SIZE", 16)
        seekBarFont.progress = fontSize - 12
        tvFontPreview.textSize = fontSize.toFloat()
        tvFontValue.text = "Current size: ${fontSize}sp"

        applyTheme(savedTheme)
    }

    private fun saveSettings() {
        val selectedTheme = when (radioGroupTheme.checkedRadioButtonId) {
            R.id.rbLight -> "light"
            R.id.rbDark -> "dark"
            R.id.rbSystem -> "system"
            else -> "light"
        }

        val sharedPref = getSharedPreferences("AppSettings", Context.MODE_PRIVATE)
        with(sharedPref.edit()) {
            putString("KEY_THEME", selectedTheme)
            putBoolean("KEY_NOTIFICATIONS", switchNotifications.isChecked)
            putString("KEY_LANGUAGE", spinnerLanguage.selectedItem.toString())
            putInt("KEY_FONT_SIZE", seekBarFont.progress + 12)
            putLong("KEY_LAST_SAVED", System.currentTimeMillis())
            apply()
        }

        applyTheme(selectedTheme)
        Toast.makeText(this, "Settings Saved!", Toast.LENGTH_SHORT).show()
    }

    private fun resetSettings() {
        val sharedPref = getSharedPreferences("AppSettings", Context.MODE_PRIVATE)
        sharedPref.edit().clear().apply()

        rbLight.isChecked = true
        switchNotifications.isChecked = true
        spinnerLanguage.setSelection(0)
        seekBarFont.progress = 4
        tvFontPreview.textSize = 16f
        tvFontValue.text = "Current size: 16sp"
        applyTheme("light")

        Toast.makeText(this, "Settings Reset!", Toast.LENGTH_SHORT).show()
    }

    private fun applyTheme(theme: String) {
        when (theme) {
            "light" -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            "dark" -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            "system" -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)
        }
    }

    private fun setupButtons() {
        btnSave.setOnClickListener { saveSettings() }
        btnReset.setOnClickListener { resetSettings() }
        btnGoToProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }
}