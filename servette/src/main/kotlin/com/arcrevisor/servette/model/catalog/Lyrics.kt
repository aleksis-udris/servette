package com.arcrevisor.servette.model.catalog

import com.arcrevisor.servette.model.catalog.song.Song
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.FetchType
import jakarta.persistence.Id
import jakarta.persistence.Index
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import org.hibernate.annotations.ColumnDefault
import org.hibernate.annotations.Generated
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.generator.EventType
import org.hibernate.type.SqlTypes
import java.util.UUID

@Entity
@Table(
    name = "lyrics",
    schema = "music_service",
    indexes = [
        Index(name = "lyrics_song_id_idx", columnList = "music_resource_id", unique = false),
    ]
)
class Lyrics {
    @Id
    @Generated(event = [EventType.INSERT])
    @ColumnDefault("uuid_generate_v1()")
    @Column(name = "lyric_id", columnDefinition = "uuid", updatable = false, nullable = false)
    var lyricsId: UUID? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "song_id")
    var song: Song? = null

    @Column(name = "bucket")
    var bucket: UUID? = null

    @Column(name = "storage_key")
    var storageKey: String? = null

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "format")
    var format: LyricFormat? = null

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Lyrics) return false
        return lyricsId != null && lyricsId == other.lyricsId
    }

    final override fun hashCode(): Int = javaClass.hashCode()
}

enum class LyricFormat {
    PLAIN_TEXT,
    TTML,
    LRC
}