package com.arcrevisor.servette.model.user

import com.arcrevisor.servette.model.auth.RefreshToken
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.FetchType
import jakarta.persistence.Id
import jakarta.persistence.Index
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import org.hibernate.annotations.ColumnDefault
import org.hibernate.annotations.CreationTimestamp
import org.hibernate.annotations.Generated
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.generator.EventType
import org.hibernate.type.SqlTypes
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.UUID

@Entity
@Table(
    name = "\"user\"",
    schema = "music_service",
    indexes = [
        Index(name = "users_email_idx", columnList = "email", unique = true),
        Index(name = "users_username_idx", columnList = "username", unique = true)
    ]
)
class User {
    @Id
    @Generated(event = [EventType.INSERT])
    @ColumnDefault("uuid_generate_v1()")
    @Column(name = "user_id", columnDefinition = "uuid", updatable = false, nullable = false)
    var userId: UUID? = null

    @Column
    var email: String = ""

    @Column
    var username: String = ""

    @Column
    var password: String = ""

    @Column
    var name: String = ""

    @Column
    var surname: String = ""

    @Column(name = "img_bucket")
    var imgBucket: String = "user_uploads"

    @Column(name = "img_storage_key")
    var imgStorageKey: String = NO_IMAGE_KEY

    @Column(name = "date_of_birth")
    lateinit var dateOfBirth: LocalDate

    @Column
    lateinit var country: String

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column
    var plan: PlanTier? = null

    @CreationTimestamp
    @Column(name = "created_at", insertable = false, updatable = false)
    val createdAt: LocalDateTime = LocalDateTime.now()

    @Column(name = "deleted_at")
    var deletedAt: LocalDateTime? = null

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    val refreshTokens: MutableSet<RefreshToken> = mutableSetOf()

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is User) return false
        return userId != null && userId == other.userId
    }

    override fun hashCode(): Int = javaClass.hashCode()

    companion object {
        const val NO_IMAGE_KEY = "no_user_image.jpg"
    }
}

enum class PlanTier() {
    BASIC,
    PREMIUM
}