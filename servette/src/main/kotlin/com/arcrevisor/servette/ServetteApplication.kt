package com.arcrevisor.servette

import com.arcrevisor.servette.config.JwtProperties
import com.arcrevisor.servette.config.StorageProperties
import com.arcrevisor.servette.config.StreamProperties
import com.arcrevisor.servette.dto.auth.AuthUser
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.boot.runApplication
import org.springframework.http.ResponseEntity
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@EnableConfigurationProperties(
	JwtProperties::class,
	StorageProperties::class,
	StreamProperties::class
)
@SpringBootApplication
@RestController
class ServetteApplication {

	data class ApiInfo(
		val message: String,
		val version: String
	)

	data class HealthInfo(
		val status: String,
		val description: String
	)

	@GetMapping("/api/info")
	fun welcome(): ApiInfo {
		return ApiInfo(
			message = "Welcome to Servette, API for Sonette!",
			version = "v0.0.1beta"
		)
	}

	@GetMapping("/api/health")
	fun health(): HealthInfo {
		return HealthInfo(
			status = "HEALTHY",
			description = "Every endpoint seems operable and stable"
		)
	}

	@GetMapping("/api/me")
	fun getCurrentUser(
		@AuthenticationPrincipal user: AuthUser
	): ResponseEntity<Map<String, String>> {
		return ResponseEntity.ok(
			mapOf(
				"userId" to user.userId,
				"username" to user.username,
				"email" to user.email
			)
		)
	}
}

fun main(args: Array<String>) {
	runApplication<ServetteApplication>(*args)
}