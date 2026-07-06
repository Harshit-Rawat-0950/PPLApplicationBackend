package com.example.demo.model

import com.fasterxml.jackson.annotation.JsonManagedReference
import jakarta.persistence.*

@Entity
@Table(name = "logbooks")
data class Logbook(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    val date: String,
    val shift: String,
    val area: String,
    val submitterId: String,

    @OneToMany(mappedBy = "logbook", cascade = [CascadeType.ALL], orphanRemoval = true)
    @JsonManagedReference
    var assets: List<LogbookAsset> = mutableListOf()
)
