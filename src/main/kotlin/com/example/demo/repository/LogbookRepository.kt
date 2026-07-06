package com.example.demo.repository

import com.example.demo.model.Logbook
import org.springframework.data.jpa.repository.JpaRepository

interface LogbookRepository : JpaRepository<Logbook, Long>
