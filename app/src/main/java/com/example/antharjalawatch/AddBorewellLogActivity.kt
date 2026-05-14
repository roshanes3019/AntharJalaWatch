package com.example.antharjalawatch

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.antharjalawatch.data.BorewellLog
import com.example.antharjalawatch.viewmodel.HomeViewModel
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import java.util.UUID

class AddBorewellLogActivity : AppCompatActivity() {

    private val viewModel: HomeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_borewell_log)

        val etVillageName: TextInputEditText = findViewById(R.id.etVillageName)
        val etDepthToWater: TextInputEditText = findViewById(R.id.etDepthToWater)
        val etTotalDepth: TextInputEditText = findViewById(R.id.etTotalDepth)
        val etYield: TextInputEditText = findViewById(R.id.etYield)
        val etDigYear: TextInputEditText = findViewById(R.id.etDigYear)
        val etLatitude: TextInputEditText = findViewById(R.id.etLatitude)
        val etLongitude: TextInputEditText = findViewById(R.id.etLongitude)
        val swAnonymous: android.widget.Switch = findViewById(R.id.swAnonymous)
        val btnSubmit: MaterialButton = findViewById(R.id.btnSubmit)
        val btnBack: android.widget.ImageButton = findViewById(R.id.btnBack)

        btnBack.setOnClickListener { finish() }

        btnSubmit.setOnClickListener {
            val villageName = etVillageName.text?.toString()?.trim()
            val depthStr = etDepthToWater.text?.toString()?.trim()
            val totalStr = etTotalDepth.text?.toString()?.trim()
            val yieldStr = etYield.text?.toString()?.trim()
            val yearStr = etDigYear.text?.toString()?.trim()
            val latStr = etLatitude.text?.toString()?.trim()
            val lngStr = etLongitude.text?.toString()?.trim()

            if (villageName.isNullOrEmpty()) {
                etVillageName.error = "Required"
                return@setOnClickListener
            }
            if (depthStr.isNullOrEmpty()) {
                etDepthToWater.error = "Required"
                return@setOnClickListener
            }
            if (totalStr.isNullOrEmpty()) {
                etTotalDepth.error = "Required"
                return@setOnClickListener
            }
            if (yieldStr.isNullOrEmpty()) {
                etYield.error = "Required"
                return@setOnClickListener
            }
            if (yearStr.isNullOrEmpty()) {
                etDigYear.error = "Required"
                return@setOnClickListener
            }

            val depth = depthStr.toFloatOrNull()
            val total = totalStr.toFloatOrNull()
            val yield = yieldStr.toFloatOrNull()
            val year = yearStr.toIntOrNull()

            if (depth == null) {
                etDepthToWater.error = "Invalid number"
                return@setOnClickListener
            }
            if (total == null) {
                etTotalDepth.error = "Invalid number"
                return@setOnClickListener
            }
            if (yield == null) {
                etYield.error = "Invalid number"
                return@setOnClickListener
            }
            if (year == null) {
                etDigYear.error = "Invalid year"
                return@setOnClickListener
            }

            val latitude = latStr?.toDoubleOrNull() ?: 17.3850
            val longitude = lngStr?.toDoubleOrNull() ?: 78.4867

            val log = BorewellLog(
                id = UUID.randomUUID().toString(),
                depthToWater = depth,
                totalDepth = total,
                yieldInches = yield,
                digYear = year,
                villageName = villageName,
                isAnonymous = swAnonymous.isChecked,
                latitude = latitude,
                longitude = longitude
            )

            viewModel.submitLog(log)
            Toast.makeText(this, "Borewell log added!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
