package com.arcrevisor.servette.repository.social

import com.arcrevisor.servette.model.auth.User
import com.arcrevisor.servette.model.social.UserSuperfavoritedSong
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface UserSuperfavoritedSongRepository : JpaRepository<UserSuperfavoritedSong, UUID> {
    @EntityGraph(attributePaths = ["song"])
    fun findAllByUser(user: User): List<UserSuperfavoritedSong>
}