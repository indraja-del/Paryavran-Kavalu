package com.example.paryavarankavalu.model

data class WasteReport(

    val imageUri: String = "",
    val wasteType: String = "",
    val status: String = "",

    val latitude: Double = 0.0,
    val longitude: Double = 0.0,

    val uploadedTime: Long = 0L,

    // admin feature
    val assignedVolunteer: String = "Not Assigned",

    val cleanedTime: Long = 0L
)