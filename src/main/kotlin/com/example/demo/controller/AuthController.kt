package com.example.demo.controller

import com.example.demo.dto.LoginRequest
import com.example.demo.dto.LoginResponse
import com.example.demo.repository.UserRepository
import com.example.demo.security.JwtUtils
import org.springframework.http.ResponseEntity
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/auth")
class AuthController(
    private val userRepository: UserRepository,
    private val jwtUtils: JwtUtils,
    private val passwordEncoder: PasswordEncoder
) {

    @PostMapping("/login")
    fun login(@RequestBody request: LoginRequest): ResponseEntity<Any> {
        val userOpt = userRepository.findByUsername(request.username)
        
        if (userOpt.isPresent) {
            val user = userOpt.get()
            if (passwordEncoder.matches(request.password, user.passwordHash)) {
                val token = jwtUtils.generateJwtToken(user.username)
                return ResponseEntity.ok(
                    LoginResponse(
                        token = token,
                        userId = user.employeeId,
                        name = user.name,
                        role = user.role
                    )
                )
            }
        }
        return ResponseEntity.status(401).body(mapOf("error" to "Invalid username or password"))
    }
}
