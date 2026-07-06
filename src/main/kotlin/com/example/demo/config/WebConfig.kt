package com.example.demo.config

import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Configuration
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer
import java.nio.file.Paths

@Configuration
class WebConfig(
    @Value("\${file.upload-dir}") private val uploadDir: String
) : WebMvcConfigurer {

    override fun addResourceHandlers(registry: ResourceHandlerRegistry) {
        val uploadPath = Paths.get(uploadDir).toFile().absolutePath
        registry.addResourceHandler("/api/v1/uploads/**")
            .addResourceLocations("file:\$uploadPath/")
    }

    @org.springframework.context.annotation.Bean
    fun objectMapper(): com.fasterxml.jackson.databind.ObjectMapper {
        return com.fasterxml.jackson.databind.ObjectMapper()
    }
}
