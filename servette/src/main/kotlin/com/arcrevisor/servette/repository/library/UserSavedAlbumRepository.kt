package com.arcrevisor.servette.repository.library

import com.arcrevisor.servette.model.auth.User
import com.arcrevisor.servette.model.library.UserSavedAlbum
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.*

@Repository
interface UserSavedAlbumRepository : JpaRepository<UserSavedAlbum, UUID> {
    @EntityGraph(attributePaths = ["album"])
    fun findAllByUser(user: User): List<UserSavedAlbum>
}