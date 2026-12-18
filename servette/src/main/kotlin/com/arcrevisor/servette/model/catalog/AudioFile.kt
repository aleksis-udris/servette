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
    name = "audio_file",
    schema = "music_service",
    indexes = [
        Index(name = "audio_file_song_id_idx", columnList = "song_id", unique = false)
    ]
)
class AudioFile {
    @Id
    @Generated(event = [EventType.INSERT])
    @ColumnDefault("uuid_generate_v1()")
    @Column(
        name = "file_id",
        columnDefinition = "uuid",
        updatable = false,
        nullable = false
    )
    var fileId: UUID? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "song_id")
    var song: Song? = null

    @Column(name = "bucket")
    var bucket: String? = null

    @Column(name = "storage_key")
    var storageKey: String? = null

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "format")
    var format: FileFormat? = null

    @Column(name = "bitrate_kbps")
    var bitrateKbps: Int? = null

    @Column(name = "file_size_bytes")
    var fileSizeBytes: Int? = null

    @Column(name = "checksum_md5")
    var checksumMD5: String? = null

    @Column(name = "cdn_url")
    var cdnUrl: String? = null

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "quality_tier")
    var qualityTier: QualityTier? = null

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is AudioFile) return false
        return fileId != null && fileId != other.fileId
    }

    override fun hashCode(): Int = javaClass.hashCode()
}

enum class QualityTier {
    LOSSLESS,
    GREAT,
    GOOD,
    FAIR
}

enum class FileFormat {
    FLAC,
    WAV,
    MP3,
    AAC,
    AIFF
}