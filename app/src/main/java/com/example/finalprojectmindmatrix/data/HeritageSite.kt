package com.example.finalprojectmindmatrix.data

data class HeritageSite(
    val id: String,
    val nameEn: String,
    val nameKn: String,
    val district: String,
    val districtKn: String,
    val dynasty: String,
    val dynastyKn: String,
    val category: String, // "Temple", "Fort", "Monolith"
    val distance: String,
    val imgRes: Int,
    val history: String,
    val historyKn: String,
    val architecture: String,
    val architectureKn: String,
    val legend: String,
    val legendKn: String,
    val hiddenFact: String,
    val hiddenFactKn: String
)
