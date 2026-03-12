package com.rigbuilder.app

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class CaseCatalogActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_catalog_case)
        val toolbar = findViewById<androidx.appcompat.widget.Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Case / Chassis"
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}