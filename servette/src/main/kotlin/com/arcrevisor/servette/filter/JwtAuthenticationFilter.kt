package com.arcrevisor.servette.filter

import com.arcrevisor.servette.dto.user.AuthUser
import com.arcrevisor.servette.service.auth.JwtService
import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource
import org.springframework.stereotype.Component
import org.springframework.web.filter.OncePerRequestFilter

@Component
class JwtAuthenticationFilter(
    private val jwtService: JwtService
) : OncePerRequestFilter() {

    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain
    ) {
        val authHeader = request.getHeader("Authorization")

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response)
            return
        }

        val token = authHeader.substring(7)

        try {
            val decodedJwt = jwtService.validateAndDecodeToken(token)
            val userId = decodedJwt.subject
                ?: throw IllegalArgumentException("Missing 'sub' claim")
            val username = decodedJwt.getClaim("username").asString()
                ?.takeIf { it.isNotBlank() }
                ?: throw IllegalArgumentException("Missing 'username' claim")
            val email = decodedJwt.getClaim("email").asString()
                ?.takeIf { it.isNotBlank() }
                ?: throw IllegalArgumentException("Missing 'email' claim")

            if (SecurityContextHolder.getContext().authentication == null) {
                val principal = AuthUser(
                    userId = userId,
                    username = username,
                    email = email
                )
                val authToken = UsernamePasswordAuthenticationToken(
                    principal,
                    null,
                    listOf(SimpleGrantedAuthority("ROLE_USER"))
                )
                authToken.details = WebAuthenticationDetailsSource().buildDetails(request)
                SecurityContextHolder.getContext().authentication = authToken
            }
        } catch (ex: Exception) {
            logger.warn("Auth failed on ${request.requestURI}: ${ex.javaClass.simpleName} - ${ex.message}")
            SecurityContextHolder.clearContext()
        }

        filterChain.doFilter(request, response)
    }
}