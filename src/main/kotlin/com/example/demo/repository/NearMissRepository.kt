package com.example.demo.repository

import com.example.demo.model.NearMiss
import org.springframework.data.jpa.repository.JpaRepository

interface NearMissRepository : JpaRepository<NearMiss, Long>
