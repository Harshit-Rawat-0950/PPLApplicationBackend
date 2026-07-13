package com.example.demo.repository

import com.example.demo.model.WorkPermit
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface WorkPermitRepository : JpaRepository<WorkPermit, Long>
