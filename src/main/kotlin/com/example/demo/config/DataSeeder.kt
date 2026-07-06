package com.example.demo.config

import com.example.demo.model.User
import com.example.demo.repository.UserRepository
import org.springframework.boot.CommandLineRunner
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.crypto.password.PasswordEncoder

@Configuration
class DataSeeder {

    @Bean
    fun initDatabase(userRepository: UserRepository, passwordEncoder: PasswordEncoder) = CommandLineRunner {
        if (userRepository.count() == 0L) {
            val user1 = User(
                username = "admin",
                passwordHash = passwordEncoder.encode("admin123")!!,
                employeeId = "EID-1042",
                role = "ADMIN"
            )
            val user2 = User(
                username = "operator",
                passwordHash = passwordEncoder.encode("operator123")!!,
                employeeId = "EID-1043",
                role = "OPERATOR"
            )
            userRepository.saveAll(listOf(user1, user2))
            println("Dummy users created!")
        }
    }
}
