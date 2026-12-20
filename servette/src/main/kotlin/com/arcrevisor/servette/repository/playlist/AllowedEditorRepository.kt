package com.arcrevisor.servette.repository.playlist

import com.arcrevisor.servette.model.auth.User
import com.arcrevisor.servette.model.playlist.AllowedEditor
import com.arcrevisor.servette.model.playlist.Playlist
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.*

@Repository
interface AllowedEditorRepository : JpaRepository<AllowedEditor, UUID> {
    @EntityGraph(attributePaths = ["user"])
    fun findAllByPlaylist(playlist: Playlist): List<AllowedEditor>

    @EntityGraph(attributePaths = ["playlist"])
    fun findAllByUser(user: User): List<AllowedEditor>
}