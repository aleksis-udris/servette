package com.arcrevisor.servette.repository.library

import com.arcrevisor.servette.model.auth.User
import com.arcrevisor.servette.model.library.UserSavedPlaylist
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface UserSavedPlaylistRepository : JpaRepository<UserSavedPlaylist, UUID> {
    @EntityGraph(attributePaths = ["playlist"])
    fun findAllByUser(user: User): List<UserSavedPlaylist>
}