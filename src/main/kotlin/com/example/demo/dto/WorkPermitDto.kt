package com.example.demo.dto

data class WorkPermitApplyDto(
    val assetName: String,
    val taskDescription: String,
    val date: String,
    val shift: String,
    val site: String,
    val applicantId: String,
    val approverId: String
)

data class WorkPermitApproveDto(
    val assignedOperatorId: String,
    val instructions: String
)

data class WorkPermitVerifyLotoDto(
    val lotoVerified: Boolean,
    val o2Reading: Double?,
    val lelReading: Double?,
    val coReading: Double?,
    val h2sNh3Reading: Double?,
    val operatorPin: String
)

data class WorkPermitCloseDto(
    val requestingAuthorityPin: String
)
