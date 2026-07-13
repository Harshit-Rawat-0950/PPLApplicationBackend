package com.example.demo.controller

import com.example.demo.dto.NearMissDto
import com.example.demo.model.NearMiss
import com.example.demo.repository.NearMissRepository
import com.fasterxml.jackson.databind.ObjectMapper
import org.springframework.beans.factory.annotation.Value
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import org.springframework.web.multipart.MultipartFile
import java.nio.file.Files
import java.nio.file.Paths
import java.nio.file.StandardCopyOption
import java.util.UUID

@RestController
@RequestMapping("/api/v1/nearmiss")
class NearMissController(
    private val nearMissRepository: NearMissRepository,
    private val objectMapper: ObjectMapper,
    @Value("\${file.upload-dir}") private val uploadDir: String
) {

    init {
        val path = Paths.get(uploadDir)
        if (!Files.exists(path)) {
            Files.createDirectories(path)
        }
    }

    @PostMapping("/submit", consumes = ["multipart/form-data"])
    fun submitNearMiss(
        @RequestPart("nearMiss") nearMissJson: String,
        @RequestPart("photo", required = false) photo: MultipartFile?
    ): ResponseEntity<Any> {
        return try {
            val dto = objectMapper.readValue(nearMissJson, NearMissDto::class.java)
            var photoUrl: String? = null

            if (photo != null && !photo.isEmpty) {
                val fileName = UUID.randomUUID().toString() + "_" + photo.originalFilename
                val targetLocation = Paths.get(uploadDir).resolve(fileName)
                Files.copy(photo.inputStream, targetLocation, StandardCopyOption.REPLACE_EXISTING)
                // In a real app, this would be the full URL (e.g. http://localhost:8080/api/v1/uploads/...)
                photoUrl = "/api/v1/uploads/$fileName"
            }

            val nearMiss = NearMiss(
                title = dto.title,
                description = dto.description,
                plantArea = dto.plantArea,
                type = dto.type,
                criticality = dto.criticality,
                probability = dto.probability,
                riskScore = dto.riskScore,
                timestamp = dto.timestamp,
                photoUrl = photoUrl
            )
            nearMissRepository.save(nearMiss)
            ResponseEntity.ok().build()
        } catch (e: Exception) {
            e.printStackTrace()
            ResponseEntity.internalServerError().body("Failed to save near miss: ${e.message}")
        }
    }

    @GetMapping
    fun getAllNearMisses(): ResponseEntity<List<NearMiss>> {
        return ResponseEntity.ok(nearMissRepository.findAll())
    }

    @PatchMapping("/{id}/resolve")
    fun resolveNearMiss(@PathVariable id: Long): ResponseEntity<Any> {
        return try {
            val nearMiss = nearMissRepository.findById(id).orElseThrow { Exception("Not found") }
            nearMiss.resolved = true
            nearMissRepository.save(nearMiss)
            ResponseEntity.ok().build()
        } catch (e: Exception) {
            e.printStackTrace()
            ResponseEntity.internalServerError().body("Failed to resolve near miss")
        }
    }
}
