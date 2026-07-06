package com.example.demo.dto

data class AssetDataDto(
    val assetTag: String,
    val standingAlarms: String,
    val maintenanceStatus: Int,
    val maintenanceDone: String
)

data class ShiftLogbookDto(
    val date: String,
    val shift: String,
    val area: String,
    val submitterId: String,
    val assets: List<AssetDataDto> = emptyList()
)
