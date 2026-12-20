package com.arcrevisor.servette.repository.catalog.album

import com.arcrevisor.servette.model.catalog.album.Album
import com.arcrevisor.servette.model.catalog.album.AlbumStats
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.*

@Repository
interface AlbumStatsRepository : JpaRepository<AlbumStats, UUID> {
    fun findTop1AlbumsByAlbum(album: Album): List<AlbumStats>
}