package com.arcrevisor.servette.model.library

import com.arcrevisor.servette.model.auth.User
import com.arcrevisor.servette.model.catalog.album.Album
import jakarta.persistence.Column
import jakarta.persistence.Embeddable
import jakarta.persistence.EmbeddedId
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.Index
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.MapsId
import jakarta.persistence.Table
import java.io.Serializable
import java.time.LocalDateTime
import java.util.UUID

@Entity
@Table(
    name = "user_saved_album",
    schema = "music_service",
    indexes = [
        Index(name = "user_saved_album_album_id_idx", columnList = "album_id", unique = false)
    ]
)
class UserSavedAlbum {
    @EmbeddedId
    var userAlbumId: UserAlbumId? = null

    @MapsId("userId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    var user: User? = null

    @MapsId("albumId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "album_id")
    var album: Album? = null

    @Column(name = "saved_at")
    var savedAt: LocalDateTime? = null
}

@Embeddable
data class UserAlbumId(
    @Column(name = "user_id")
    var userId: UUID? = null,

    @Column(name = "album_id")
    var albumId: UUID? = null
) : Serializable