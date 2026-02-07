package com.brians.mytriapp.models





data class Project(
    val title: String,
    val creator: String,
    val imageResId: Int,
    val currentAmount: Double, // Must be Double for currency
    val goalAmount: Double,    // Must be Double for currency
    val category: String,
    val status: String,
    val progress: Float

)
