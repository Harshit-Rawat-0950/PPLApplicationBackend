package com.example.demo.controller

import com.example.demo.model.User
import com.example.demo.repository.UserRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/users")
class UserController(
    private val userRepository: UserRepository
) {

    @GetMapping
    fun getUsersByRole(@RequestParam(required = false) role: String?): ResponseEntity<List<User>> {
        return if (role != null) {
            ResponseEntity.ok(userRepository.findByRole(role))
        } else {
            ResponseEntity.ok(userRepository.findAll())
        }
    }
}
