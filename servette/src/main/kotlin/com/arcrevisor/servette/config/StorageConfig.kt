package com.arcrevisor.servette.config

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "servette.storage")
data class StorageProperties (
    val storageDirectory: String,
)