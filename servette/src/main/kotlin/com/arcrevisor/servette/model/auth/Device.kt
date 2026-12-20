package com.arcrevisor.servette.model.auth

import jakarta.persistence.*
import org.hibernate.annotations.ColumnDefault
import org.hibernate.annotations.Generated
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.generator.EventType
import org.hibernate.type.SqlTypes
import java.time.LocalDateTime
import java.util.*

@Entity
@Table(
    name = "device",
    schema = "music_service",
    indexes = [Index(name = "device_user_id_idx", columnList = "user_id", unique = false)]
)
class Device {
    @Id
    @Generated(event = [EventType.INSERT])
    @ColumnDefault("uuid_generate_v1()")
    @Column(name = "device_id", columnDefinition = "uuid", updatable = false, nullable = false)
    var deviceId: UUID? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name ="user_id")
    var user: User? = null

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column
    var type: DeviceType? = null

    @Column(name = "verified_at")
    var verifiedAt: LocalDateTime? = null

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Device) return false
        return deviceId != null && deviceId == other.deviceId
    }

    override fun hashCode(): Int = javaClass.hashCode()
}

enum class DeviceType {
    MOBILE,
    COMPUTER,
    TV
}