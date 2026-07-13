package com.example.demo.dto

data class NearMissDto(
    val title: String = "",
    val description: String = "",
    val plantArea: String = "",
    val type: String = "",
    val criticality: String = "",
    val probability: String = "",
    val riskScore: Int = 0,
    val timestamp: String = ""
)
