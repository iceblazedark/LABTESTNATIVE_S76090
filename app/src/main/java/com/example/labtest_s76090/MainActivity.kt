package com.example.labtest_s76090

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.labtest_s76090.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        Log.d("LC_Main", "onCreate")
        showCount()
        binding.btnCalculate.setOnClickListener { onCalculate() }
    }

    override fun onStart() {
        super.onStart()
        Log.d("LC_Main", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("LC_Main", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("LC_Main", "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("LC_Main", "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("LC_Main", "onDestroy")
    }

    private fun showCount() {
        binding.textCount.text = "Calculations today: ${viewModel.count}"
    }

    fun calculateFee(hours: Int, isCar: Boolean): Double {
        val rate = if (isCar) 2.0 else 1.0
        val cap = if (isCar) 10.0 else 5.0
        return minOf(hours * rate, cap)
    }

    private fun onCalculate() {
        val rawPlate = binding.editPlate.text.toString().trim()
        if (rawPlate.isEmpty()) {
            binding.textError.text = "Please enter plate number."
            return
        }

        val hours = binding.editHours.text.toString().toIntOrNull()
        if (hours == null || hours !in 1..24) {
            binding.textError.text = "Hours must be 1 to 24."
            return
        }

        val plate = rawPlate.uppercase()
        val isCar = binding.radioCar.isChecked
        val vehicle = if (isCar) "Car" else "Motorcycle"
        val fee = calculateFee(hours, isCar)
        binding.textError.text = ""

        viewModel.count += 1
        showCount()

        val intent = Intent(this, ResultActivity::class.java).apply {
            putExtra("plate", plate)
            putExtra("vehicle", vehicle)
            putExtra("hours", hours)
            putExtra("fee", fee)
        }
        startActivity(intent)
    }
}
