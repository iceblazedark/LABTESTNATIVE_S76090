package com.example.labtest_s76090

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.labtest_s76090.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)
        Log.d("LC_Result", "onCreate")

        val plate = intent.getStringExtra("plate") ?: ""
        val vehicle = intent.getStringExtra("vehicle") ?: ""
        val hours = intent.getIntExtra("hours", 0)
        val fee = intent.getDoubleExtra("fee", 0.0)

        binding.textPlate.text = "Plate: $plate"
        binding.textVehicle.text = "Vehicle: $vehicle"
        binding.textHours.text = "Hours: $hours"
        binding.textFee.text = "Total fee: RM %.2f".format(fee)

        binding.btnNew.setOnClickListener {
            finish()
        }

        binding.btnShare.setOnClickListener {
            val shareText = "Plate $plate parked $hours hours, fee RM %.2f".format(fee)
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, shareText)
            }
            startActivity(Intent.createChooser(shareIntent, null))
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d("LC_Result", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("LC_Result", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("LC_Result", "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("LC_Result", "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("LC_Result", "onDestroy")
    }
}
