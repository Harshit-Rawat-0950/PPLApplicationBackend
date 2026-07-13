package com.example.demo.model

import jakarta.persistence.*

@Entity
@Table(name = "near_misses")
data class NearMiss(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    val title: String,
    
    @Column(length = 1000)
    val description: String,
    
    val plantArea: String,
    val type: String, // e.g. "Unsafe Action", "Unsafe Site"
    val criticality: String,
    val probability: String,
    val riskScore: Int,
    val timestamp: String,
    val photoUrl: String? = null,
    var resolved: Boolean = false
)
