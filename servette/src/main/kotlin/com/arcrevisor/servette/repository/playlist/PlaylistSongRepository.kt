package com.arcrevisor.servette.repository.playlist

import com.arcrevisor.servette.model.playlist.Playlist
import com.arcrevisor.servette.model.playlist.PlaylistSong
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import java.util.*

@Repository
interface PlaylistSongRepository : JpaRepository<PlaylistSong, UUID> {
    @Query("SELECT COALESCE(MAX(pt.position), 0) FROM PlaylistSong pt WHERE pt.playlist = :playlist")
    fun findMaxPositionByPlaylist(@Param("playlist") playlist: Playlist): Int

    fun findAllBySongTitleContainingIgnoreCase(title: String): List<PlaylistSong>
}