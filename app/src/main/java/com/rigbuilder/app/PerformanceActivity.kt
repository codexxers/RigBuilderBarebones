package com.rigbuilder.app

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class PerformanceActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_performance)
        val toolbar = findViewById<androidx.appcompat.widget.Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Can I Run It?"
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}