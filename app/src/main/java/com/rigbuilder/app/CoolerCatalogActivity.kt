package com.rigbuilder.app

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class CoolerCatalogActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_catalog_cooler)
        val toolbar = findViewById<androidx.appcompat.widget.Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "CPU Cooler"
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}