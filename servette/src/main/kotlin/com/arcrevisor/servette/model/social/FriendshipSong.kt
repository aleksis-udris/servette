package com.arcrevisor.servette.model.social

import com.arcrevisor.servette.model.auth.User
import com.arcrevisor.servette.model.catalog.song.Song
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
    name = "friendship_song",
    schema = "music_service"
)
class FriendshipSong {
    @Id
    @Generated(event = [EventType.INSERT])
    @ColumnDefault("uuid_generate_v1()")
    @Column(name = "friendship_song_id", columnDefinition = "uuid", updatable = false, nullable = false)
    var friendshipSongId: UUID? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    var user: User? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "second_user_id")
    var secondUser: User? = null

    @JoinColumn(name = "song_id")
    @ManyToOne(fetch = FetchType.LAZY)
    var song: Song? = null

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "state")
    var state: SongState? = SongState.SUGGESTED

    @Column(name = "created_at")
    var createdAt: LocalDateTime? = LocalDateTime.now()

    @Column(name = "accepted_at")
    var acceptedAt: LocalDateTime? = null

    @Column(name = "expires_by")
    var expiresBy: LocalDateTime? = null

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is FriendshipSong) return false
        return friendshipSongId != null && friendshipSongId == other.friendshipSongId
    }

    override fun hashCode(): Int = javaClass.hashCode()
}

enum class SongState {
    SUGGESTED,
    ACCEPTED,
    REJECTED
}