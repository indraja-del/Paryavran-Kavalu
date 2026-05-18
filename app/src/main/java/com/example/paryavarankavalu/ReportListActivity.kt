package com.example.paryavarankavalu

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.paryavarankavalu.model.WasteReport
import com.google.firebase.firestore.FirebaseFirestore
import java.text.SimpleDateFormat
import java.util.*

class ReportListActivity : AppCompatActivity() {

    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_report_list)

        loadReports()
    }

    private fun loadReports() {

        db.collection("reports")
            .get()
            .addOnSuccessListener { result ->

                val container = findViewById<TextView>(R.id.textContainer)
                val builder = StringBuilder()

                for (doc in result) {

                    val report = doc.toObject(WasteReport::class.java)

                    // ✅ FIX TIME HERE
                    val formattedTime = if (report.uploadedTime > 0) {
                        SimpleDateFormat("dd-MM-yyyy HH:mm", Locale.getDefault())
                            .format(Date(report.uploadedTime))
                    } else {
                        "Unknown"
                    }

                    builder.append(
                        "Waste: ${report.wasteType}\n" +
                                "Status: ${report.status}\n" +
                                "Lat: ${report.latitude}\n" +
                                "Lng: ${report.longitude}\n" +
                                "Time: $formattedTime\n\n"
                    )
                }

                container.text = builder.toString()
            }
    }
}