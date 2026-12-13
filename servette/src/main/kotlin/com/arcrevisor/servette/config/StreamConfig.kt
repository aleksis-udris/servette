package com.arcrevisor.servette.config

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "servette.stream")
data class StreamProperties(
    val chunkSize: Long
)