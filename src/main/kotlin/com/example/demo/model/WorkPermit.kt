package com.example.demo.model

import jakarta.persistence.*

@Entity
@Table(name = "work_permits")
data class WorkPermit(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    val assetName: String,
    val taskDescription: String,
    val date: String,
    val shift: String,
    
    @Column(nullable = false, columnDefinition = "varchar(255) default 'Unknown'")
    val site: String,
    
    val applicantId: String,
    val approverId: String,
    
    var assignedOperatorId: String? = null,
    var instructions: String? = null,
    
    var lotoVerified: Boolean = false,
    var o2Reading: Double? = null,
    var lelReading: Double? = null,
    var coReading: Double? = null,
    var h2sNh3Reading: Double? = null,
    var operatorSignaturePin: String? = null,
    var requestingAuthoritySignaturePin: String? = null,
    
    var status: String = "PENDING"
)
