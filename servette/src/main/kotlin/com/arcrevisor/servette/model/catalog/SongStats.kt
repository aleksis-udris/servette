package com.arcrevisor.servette.model.catalog

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.MapsId
import jakarta.persistence.OneToOne
import jakarta.persistence.Table
import org.hibernate.annotations.ColumnDefault
import org.hibernate.annotations.Generated
import org.hibernate.annotations.Immutable
import org.hibernate.generator.EventType
import java.util.UUID

@Entity
@Table(
    name = "song_stats_mv",
    schema = "music_service"
)
@Immutable
class SongStats {

    @Id
    @Column(name = "song_id", columnDefinition = "uuid", updatable = false, nullable = false)
    var songId: UUID? = null

    @MapsId
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "song_id")
    var song: Song? = null

    @Column(name = "total_plays", updatable = false, nullable = true)
    var totalPlays: Long = 0

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is SongStats) return false
        return songId != null && songId == other.songId
    }

    override fun hashCode(): Int = javaClass.hashCode()
}