package com.example.travelplanner.model

data class Trip(
    val id: Int = 0,
    val destination: String,
    val description: String,
    val date: String,
    val budget: String,
    val isDone: Boolean = false
)
