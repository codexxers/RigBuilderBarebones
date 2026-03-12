package com.rigbuilder.app

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.rigbuilder.app.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        binding.rowCpu.setOnClickListener { open(CpuCatalogActivity::class.java) }
        binding.rowMotherboard.setOnClickListener { open(MotherboardCatalogActivity::class.java) }
        binding.rowRam.setOnClickListener { open(RamCatalogActivity::class.java) }
        binding.rowGpu.setOnClickListener { open(GpuCatalogActivity::class.java) }
        binding.rowStorage.setOnClickListener { open(StorageCatalogActivity::class.java) }
        binding.rowCooler.setOnClickListener { open(CoolerCatalogActivity::class.java) }
        binding.rowCase.setOnClickListener { open(CaseCatalogActivity::class.java) }
        binding.rowPsu.setOnClickListener { open(PsuCatalogActivity::class.java) }
        binding.rowFan.setOnClickListener { open(FanCatalogActivity::class.java) }
        binding.btnCanIRunIt.setOnClickListener { open(PerformanceActivity::class.java) }
    }

    private fun <T> open(clazz: Class<T>) {
        startActivity(Intent(this, clazz))
    }
}
