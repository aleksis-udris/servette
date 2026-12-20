package com.arcrevisor.servette.model.catalog.album

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.MapsId
import jakarta.persistence.OneToOne
import jakarta.persistence.Table
import org.hibernate.annotations.Immutable
import java.util.UUID

@Entity
@Table(name = "album_stats", schema = "music_service")
@Immutable
class AlbumStats(
    @Id
    @Column(name = "album_id")
    var albumId: UUID,

    @MapsId
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "album_id")
    var album: Album,

    @Column(name = "total_listens")
    var totalListens: Int = 0
)