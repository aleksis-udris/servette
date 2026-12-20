package com.arcrevisor.servette.model.library

import com.arcrevisor.servette.model.auth.Device
import com.arcrevisor.servette.model.auth.User
import com.arcrevisor.servette.model.catalog.AudioFile
import com.arcrevisor.servette.model.catalog.song.Song
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.Id
import jakarta.persistence.Index
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import org.hibernate.annotations.ColumnDefault
import org.hibernate.annotations.Generated
import org.hibernate.generator.EventType
import java.time.LocalDateTime
import java.util.UUID

@Entity
@Table(
    name = "user_history",
    schema = "music_service",
    indexes = [
        Index(name = "user_history_song_id_idx", columnList = "song_id", unique = false),
        Index(name = "user_history_user_id_idx", columnList = "user_id", unique = false),
        Index(name = "user_history_user_played_song", columnList = "user_id, played_at, song_id", unique = true)
    ]
)
class UserHistory {
    @Id
    @Generated(event = [EventType.INSERT])
    @ColumnDefault("uuid_generate_v1()")
    @Column(name = "playback_id", columnDefinition = "uuid", updatable = false, nullable = false)
    var playbackId: UUID? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    var user: User? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "device_id", nullable = false)
    var device: Device? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "song_id", nullable = false)
    var song: Song? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "file_id", nullable = false)
    var file: AudioFile? = null

    @Column(name = "played_at", nullable = false)
    var playedAt: LocalDateTime? = LocalDateTime.now()

    @Column(name = "listened_for_ms")
    var listenedForMs: Int? = null

    @Column(name = "skipped_at_ms")
    var skippedAt: Int? = null

    @Column(name = "ip_country")
    var ipCountry: String? = null

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is UserHistory) return false
        return playbackId != null && playbackId == other.playbackId
    }

    override fun hashCode(): Int = javaClass.hashCode()
}