package com.arcrevisor.servette.repository.library

import com.arcrevisor.servette.model.auth.User
import com.arcrevisor.servette.model.library.UserFavoriteSong
import com.arcrevisor.servette.model.library.UserSongId
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface UserFavoriteSongRepository : JpaRepository<UserFavoriteSong, UserSongId> {
    @EntityGraph(attributePaths = ["song"])
    fun findAllByUser(user: User): List<UserFavoriteSong>
}