package com.arcrevisor.servette.model.catalog.song

import com.arcrevisor.servette.model.catalog.Mood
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
import java.util.UUID

@Entity
@Table(
    name = "song_mood",
    schema = "music_service",
    indexes = [
        Index(name = "song_mood_song_id_idx", columnList = "song_id", unique = false)
    ]
)
class SongMood {
    @EmbeddedId
    var songMoodId: SongMoodId? = null

    @MapsId("songId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "song_id")
    var song: Song? = null

    @MapsId("moodId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mood_id")
    var mood: Mood? = null

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is SongMood) return false
        return songMoodId != null && songMoodId == other.songMoodId
    }

    override fun hashCode(): Int = javaClass.hashCode()
}

@Embeddable
data class SongMoodId(
    @Column(name = "mood_id")
    var moodId: UUID? = null,

    @Column(name = "song_id")
    var songId: UUID? = null
) : Serializable