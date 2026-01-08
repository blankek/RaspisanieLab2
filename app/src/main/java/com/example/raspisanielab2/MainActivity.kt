package com.example.raspisanielab2

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.raspisanielab2.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.main_container, RootFragment())
                .commit()
        }
    }
}