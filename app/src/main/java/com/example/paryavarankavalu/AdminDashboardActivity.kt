package com.example.paryavarankavalu

import android.os.Bundle
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.paryavarankavalu.model.WasteReport
import com.google.firebase.firestore.FirebaseFirestore
import java.text.SimpleDateFormat
import java.util.*

class AdminDashboardActivity : AppCompatActivity() {

    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val scrollView = ScrollView(this)
        val layout = LinearLayout(this)

        layout.orientation = LinearLayout.VERTICAL
        layout.layoutParams = ViewGroup.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )

        scrollView.addView(layout)
        setContentView(scrollView)

        loadReports(layout)
    }

    private fun loadReports(layout: LinearLayout) {

        db.collection("reports")
            .get()
            .addOnSuccessListener { result ->

                layout.removeAllViews()

                for (doc in result) {

                    val id = doc.id
                    val report = doc.toObject(WasteReport::class.java)

                    val sdf = SimpleDateFormat("dd-MM-yyyy HH:mm", Locale.getDefault())

                    val time = if (report.uploadedTime > 0)
                        sdf.format(Date(report.uploadedTime))
                    else
                        "Unknown"

                    val text = TextView(this)
                    text.text =
                        "Type: ${report.wasteType}\n" +
                                "Status: ${report.status}\n" +
                                "Time: $time\n" +
                                "Assigned: ${report.assignedVolunteer}\n"

                    val assignBtn = Button(this)
                    assignBtn.text = "Assign Volunteer"

                    val cleanBtn = Button(this)
                    cleanBtn.text = "Mark as Cleaned"

                    val deleteBtn = Button(this)
                    deleteBtn.text = "Delete"

                    // ---------------- ASSIGN VOLUNTEER ----------------
                    assignBtn.setOnClickListener {

                        val volunteerName = "Volunteer-1"

                        db.collection("reports")
                            .document(id)
                            .update(
                                mapOf(
                                    "status" to "ASSIGNED",
                                    "assignedVolunteer" to volunteerName
                                )
                            )
                            .addOnSuccessListener {
                                Toast.makeText(this, "Volunteer Assigned", Toast.LENGTH_SHORT).show()
                                loadReports(layout)
                            }
                    }

                    // ---------------- MARK CLEANED ----------------
                    cleanBtn.setOnClickListener {

                        db.collection("reports")
                            .document(id)
                            .update(
                                mapOf(
                                    "status" to "CLEANED",
                                    "cleanedTime" to System.currentTimeMillis()
                                )
                            )
                            .addOnSuccessListener {
                                Toast.makeText(this, "Marked Cleaned", Toast.LENGTH_SHORT).show()
                                loadReports(layout)
                            }
                    }

                    // ---------------- DELETE ----------------
                    deleteBtn.setOnClickListener {

                        db.collection("reports")
                            .document(id)
                            .delete()
                            .addOnSuccessListener {
                                Toast.makeText(this, "Deleted", Toast.LENGTH_SHORT).show()
                                loadReports(layout)
                            }
                    }

                    layout.addView(text)
                    layout.addView(assignBtn)
                    layout.addView(cleanBtn)
                    layout.addView(deleteBtn)
                }
            }
            .addOnFailureListener {
                Toast.makeText(this, "Failed to load reports", Toast.LENGTH_SHORT).show()
            }
    }
}