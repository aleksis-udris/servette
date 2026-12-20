package com.arcrevisor.servette.repository.playlist

import com.arcrevisor.servette.model.playlist.Playlist
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.*

@Repository
interface PlaylistRepository : JpaRepository<Playlist, UUID> {
    fun findAllByTitleContainingIgnoreCase(name: String): List<Playlist>

    fun findTop6By(): List<Playlist>
}