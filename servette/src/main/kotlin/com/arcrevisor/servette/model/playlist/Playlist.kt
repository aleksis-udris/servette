package com.arcrevisor.servette.model.playlist

import com.arcrevisor.servette.model.auth.User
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
    name = "playlist",
    schema = "music_service",
    indexes = [
        Index(name = "playlist_user_id_idx", columnList = "user_id", unique = false)
    ]
)
class Playlist {
    @Id
    @Generated(event = [EventType.INSERT])
    @ColumnDefault("uuid_generate_v1()")
    @Column(name = "playlist_id", columnDefinition = "uuid", updatable = false, nullable = false)
    var playlistId: UUID? = null

    @JoinColumn(name = "user_id")
    @ManyToOne
    var user: User? = null

    @Column(name = "title")
    var title: String? = null

    @Column(name = "description")
    var description: String? = null

    @Column(name = "img_bucket")
    var imgBucket: String? = null

    @Column(name = "img_storage_key")
    var imgStorageKey: String? = null

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "playlist_visibility")
    var playlistVisibility: Visibility? = null

    @Column(name = "total_tracks")
    var totalTracks: Int = 0

    @Column(name = "created_at")
    var createdAt: LocalDateTime = LocalDateTime.now()

    @Column(name = "updated_at")
    var updatedAt: LocalDateTime = LocalDateTime.now()

    @OneToMany(mappedBy = "playlist")
    var playlistSongs: MutableList<PlaylistSong> = mutableListOf()

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Playlist) return false
        return playlistId != null && playlistId == other.playlistId
    }

    override fun hashCode(): Int = javaClass.hashCode()
}

enum class Visibility {
    PUBLIC,
    PRIVATE,
    PRIVILEGED
}