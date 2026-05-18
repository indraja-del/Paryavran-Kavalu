package com.example.paryavarankavalu

import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore
import java.util.*

class ReportActivity : AppCompatActivity() {

    private lateinit var imageView: ImageView
    private lateinit var spinner: Spinner
    private lateinit var tvLocation: TextView

    private var imageUri: Uri? = null

    private val db = FirebaseFirestore.getInstance()

    private var latitude = 0.0
    private var longitude = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_report)

        imageView = findViewById(R.id.imagePreview)
        spinner = findViewById(R.id.spinnerWaste)
        tvLocation = findViewById(R.id.tvLocation)

        val btnSelect = findViewById<Button>(R.id.btnSelectImage)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        // FIXED WASTE TYPES (FILTERING WORKS)
        val wasteTypes = arrayOf("Plastic", "Glass", "Organic", "Metal", "E-Waste")

        spinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            wasteTypes
        )

        // IMAGE PICK
        btnSelect.setOnClickListener {
            imagePicker.launch("image/*")
        }

        // SUBMIT
        btnSubmit.setOnClickListener {
            uploadReport()
        }

        // DEFAULT LOCATION (YOU CAN REPLACE WITH GPS LATER)
        latitude = 12.9716
        longitude = 77.5946

        tvLocation.text = "Lat: $latitude , Lng: $longitude"
    }

    // IMAGE PICKER
    private val imagePicker =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) {
                imageUri = uri
                imageView.setImageURI(uri)
            }
        }

    // UPLOAD FUNCTION (FIXED)
    private fun uploadReport() {

        if (imageUri == null) {
            Toast.makeText(this, "Please select image", Toast.LENGTH_SHORT).show()
            return
        }

        val report = hashMapOf(
            "imageUri" to imageUri.toString(),
            "wasteType" to spinner.selectedItem.toString(),
            "status" to "REPORTED",
            "latitude" to latitude,
            "longitude" to longitude,

            // ✅ FIXED TIME FIELD
            "uploadedTime" to System.currentTimeMillis()
        )

        db.collection("reports")
            .add(report)
            .addOnSuccessListener {
                Toast.makeText(this, "Report Uploaded Successfully", Toast.LENGTH_SHORT).show()
                finish()
            }
            .addOnFailureListener {
                Toast.makeText(this, "Upload Failed", Toast.LENGTH_SHORT).show()
            }
    }
}