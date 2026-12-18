package com.arcrevisor.servette.model.catalog.album

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.Id
import jakarta.persistence.Table
import jakarta.persistence.Index
import org.hibernate.annotations.ColumnDefault
import org.hibernate.annotations.Generated
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.generator.EventType
import org.hibernate.type.SqlTypes
import java.time.LocalDateTime
import java.util.UUID

@Entity
@Table(
    name = "album",
    schema = "music_service",
    indexes = [
        Index(name = "album_title_idx", columnList = "title", unique = false)
    ]
)
class Album {
    @Id
    @Generated(event = [EventType.INSERT])
    @ColumnDefault("uuid_generate_v1()")
    @Column(name = "album_id", columnDefinition = "uuid", updatable = false, nullable = false)
    var albumId: UUID? = null

    @Column(name = "title")
    var title: String? = null

    @Column(name = "img_bucket")
    var imgBucket: String? = null

    @Column(name = "img_storage_key")
    var imgStorageKey: String? = null

    @Column(name = "release_date")
    var releaseDate: LocalDateTime? = null

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "type")
    var type: AlbumType? = null

    @Column(name = "total_tracks")
    var totalTracks: Int? = null

    @Column(name = "duration_ms")
    var durationMs: Int? = null

    @Column(name = "created_at")
    var createdAt: LocalDateTime? = LocalDateTime.now()

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Album) return false
        return albumId != null && albumId == other.albumId
    }

    override fun hashCode(): Int = javaClass.hashCode()
}

enum class AlbumType {
    ALBUM,
    EP,
    SINGLE,
}