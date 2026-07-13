package com.example.demo.controller

import com.example.demo.dto.WorkPermitApplyDto
import com.example.demo.dto.WorkPermitApproveDto
import com.example.demo.model.WorkPermit
import com.example.demo.repository.WorkPermitRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/workpermit")
class WorkPermitController(
    private val workPermitRepository: WorkPermitRepository
) {

    @PostMapping("/apply")
    fun applyForPermit(@RequestBody dto: WorkPermitApplyDto): ResponseEntity<Any> {
        return try {
            val permit = WorkPermit(
                assetName = dto.assetName,
                taskDescription = dto.taskDescription,
                date = dto.date,
                shift = dto.shift,
                site = dto.site,
                applicantId = dto.applicantId,
                approverId = dto.approverId
            )
            workPermitRepository.save(permit)
            ResponseEntity.ok().build()
        } catch (e: Exception) {
            e.printStackTrace()
            ResponseEntity.internalServerError().body("Failed to apply for permit: ${e.message}")
        }
    }

    @GetMapping
    fun getAllPermits(): ResponseEntity<List<WorkPermit>> {
        return ResponseEntity.ok(workPermitRepository.findAll())
    }

    @PatchMapping("/{id}/approve")
    fun approvePermit(
        @PathVariable id: Long,
        @RequestBody dto: WorkPermitApproveDto
    ): ResponseEntity<Any> {
        return try {
            val permit = workPermitRepository.findById(id).orElseThrow { Exception("Permit not found") }
            permit.assignedOperatorId = dto.assignedOperatorId
            permit.instructions = dto.instructions
            permit.status = "APPROVED"
            workPermitRepository.save(permit)
            ResponseEntity.ok().build()
        } catch (e: Exception) {
            e.printStackTrace()
            ResponseEntity.internalServerError().body("Failed to approve permit")
        }
    }

    @PatchMapping("/{id}/verify-loto")
    fun verifyLoto(
        @PathVariable id: Long,
        @RequestBody dto: com.example.demo.dto.WorkPermitVerifyLotoDto
    ): ResponseEntity<Any> {
        return try {
            val permit = workPermitRepository.findById(id).orElseThrow { Exception("Permit not found") }
            if (permit.status != "APPROVED") {
                return ResponseEntity.badRequest().body("Permit is not in APPROVED state")
            }
            permit.lotoVerified = dto.lotoVerified
            permit.o2Reading = dto.o2Reading
            permit.lelReading = dto.lelReading
            permit.coReading = dto.coReading
            permit.h2sNh3Reading = dto.h2sNh3Reading
            permit.operatorSignaturePin = dto.operatorPin
            permit.status = "LOTO_VERIFIED"
            workPermitRepository.save(permit)
            ResponseEntity.ok().build()
        } catch (e: Exception) {
            e.printStackTrace()
            ResponseEntity.internalServerError().body("Failed to verify LOTO")
        }
    }

    @PatchMapping("/{id}/close")
    fun closePermit(
        @PathVariable id: Long,
        @RequestBody dto: com.example.demo.dto.WorkPermitCloseDto
    ): ResponseEntity<Any> {
        return try {
            val permit = workPermitRepository.findById(id).orElseThrow { Exception("Permit not found") }
            if (permit.status != "LOTO_VERIFIED") {
                return ResponseEntity.badRequest().body("Permit is not in LOTO_VERIFIED state")
            }
            permit.requestingAuthoritySignaturePin = dto.requestingAuthorityPin
            permit.status = "CLOSED"
            workPermitRepository.save(permit)
            ResponseEntity.ok().build()
        } catch (e: Exception) {
            e.printStackTrace()
            ResponseEntity.internalServerError().body("Failed to close permit")
        }
    }

    @PatchMapping("/{id}/reject")
    fun rejectPermit(
        @PathVariable id: Long
    ): ResponseEntity<Any> {
        return try {
            val permit = workPermitRepository.findById(id).orElseThrow { Exception("Permit not found") }
            if (permit.status != "PENDING") {
                return ResponseEntity.badRequest().body("Permit is not in PENDING state")
            }
            permit.status = "REJECTED"
            workPermitRepository.save(permit)
            ResponseEntity.ok().build()
        } catch (e: Exception) {
            e.printStackTrace()
            ResponseEntity.internalServerError().body("Failed to reject permit")
        }
    }
}
