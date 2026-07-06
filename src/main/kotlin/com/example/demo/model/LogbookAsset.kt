package com.example.demo.model

import com.fasterxml.jackson.annotation.JsonBackReference
import jakarta.persistence.*

@Entity
@Table(name = "logbook_assets")
data class LogbookAsset(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "logbook_id")
    @JsonBackReference
    var logbook: Logbook? = null,

    val assetTag: String,
    
    @Column(length = 1000)
    val standingAlarms: String,
    
    val maintenanceStatus: Int,
    val maintenanceDone: String
)
