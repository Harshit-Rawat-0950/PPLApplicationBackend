package com.example.demo.controller

import com.example.demo.dto.ShiftLogbookDto
import com.example.demo.model.Logbook
import com.example.demo.service.LogbookService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/logbooks")
class LogbookController(
    private val logbookService: LogbookService
) {

    @PostMapping("/submit")
    fun submitLogbook(@RequestBody dto: ShiftLogbookDto): ResponseEntity<Any> {
        return try {
            logbookService.saveLogbook(dto)
            ResponseEntity.ok().build()
        } catch (e: Exception) {
            e.printStackTrace()
            ResponseEntity.internalServerError().body("Failed to save logbook: \${e.message}")
        }
    }

    @GetMapping
    fun getAllLogbooks(
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "20") size: Int
    ): ResponseEntity<List<Logbook>> {
        // Simple findAll for now. In a real app, use Pageable
        return ResponseEntity.ok(logbookService.getAllLogbooks())
    }
}
