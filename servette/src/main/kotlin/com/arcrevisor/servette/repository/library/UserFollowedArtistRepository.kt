package com.arcrevisor.servette.repository.library

import com.arcrevisor.servette.model.auth.User
import com.arcrevisor.servette.model.library.UserFollowedArtist
import com.arcrevisor.servette.model.library.UserFollowedArtistId
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface UserFollowedArtistRepository : JpaRepository<UserFollowedArtist, UserFollowedArtistId> {
    @EntityGraph(attributePaths = ["artist"])
    fun findAllByUser(user: User): List<UserFollowedArtist>
}