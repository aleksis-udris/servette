package com.arcrevisor.servette.repository.social

import com.arcrevisor.servette.model.auth.User
import com.arcrevisor.servette.model.social.FriendshipSong
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface FriendshipSongRepository : JpaRepository<FriendshipSong, UUID> {
    @EntityGraph(attributePaths = ["user", "secondUser", "song"])
    fun findAllByUserOrSecondUser(user: User, secondUser: User): List<FriendshipSong>
}