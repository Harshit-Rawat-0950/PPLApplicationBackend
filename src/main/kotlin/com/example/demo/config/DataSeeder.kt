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
        if (userRepository.findByUsername("ramesh").isEmpty) {
            val users = listOf(
                User(name = "Rajesh Sharma", username = "rajesh", passwordHash = passwordEncoder.encode("password123")!!, employeeId = "EID-1050", role = "OPERATIONS_HEAD"),
                User(name = "Vikram Singh", username = "vikram", passwordHash = passwordEncoder.encode("password123")!!, employeeId = "EID-1051", role = "OPERATIONS_HEAD"),
                User(name = "B B pani", username = "bbpani", passwordHash = passwordEncoder.encode("password123")!!, employeeId = "EID-1052", role = "OPERATIONS_HEAD"),
                User(name = "Mani Kumar", username = "mani", passwordHash = passwordEncoder.encode("password123")!!, employeeId = "EID-1060", role = "MAINTENANCE_HEAD"),
                User(name = "Anita Desai", username = "anita", passwordHash = passwordEncoder.encode("password123")!!, employeeId = "EID-1061", role = "MAINTENANCE_HEAD"),
                User(name = "Ramesh Patel", username = "ramesh", passwordHash = passwordEncoder.encode("password123")!!, employeeId = "EID-1070", role = "WORKER"),
                User(name = "Suresh Reddy", username = "suresh", passwordHash = passwordEncoder.encode("password123")!!, employeeId = "EID-1071", role = "WORKER"),
                User(name = "Amit Verma", username = "amit", passwordHash = passwordEncoder.encode("password123")!!, employeeId = "EID-1080", role = "OPERATOR"),
                User(name = "Neha Gupta", username = "neha", passwordHash = passwordEncoder.encode("password123")!!, employeeId = "EID-1081", role = "OPERATOR")
            )
            userRepository.saveAll(users)
            println("Dummy users created!")
        }
    }
}
