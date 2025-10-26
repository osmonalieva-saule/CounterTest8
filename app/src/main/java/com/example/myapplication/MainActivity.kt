package com.example.myapplication

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var counterPrefs: CounterPrefs
    private var counter = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        counterPrefs = CounterPrefs(this)
        counter = counterPrefs.getCounter()
        binding.tvCounter.text = counter.toString()

        binding.btnIncrease.setOnClickListener {
            counter++
            binding.tvCounter.text = counter.toString()
            counterPrefs.saveCounter(counter)
        }
    }
}