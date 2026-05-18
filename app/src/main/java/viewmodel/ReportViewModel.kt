package com.example.paryavarankavalu.viewmodel

import com.google.firebase.firestore.FirebaseFirestore
import com.example.paryavarankavalu.model.WasteReport

class ReportViewModel {

    private val db = FirebaseFirestore.getInstance()

    fun getReports(callback: (List<WasteReport>) -> Unit) {

        db.collection("reports")
            .get()
            .addOnSuccessListener { result ->

                val list = result.mapNotNull { it.toObject(WasteReport::class.java) }
                callback(list)

            }
    }
}