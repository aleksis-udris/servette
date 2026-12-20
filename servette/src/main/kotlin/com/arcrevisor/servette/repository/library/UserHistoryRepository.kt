package com.arcrevisor.servette.repository.library

import com.arcrevisor.servette.model.auth.User
import com.arcrevisor.servette.model.library.UserHistory
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface UserHistoryRepository : JpaRepository<UserHistory, UUID> {
    @EntityGraph(attributePaths = ["song", "device"])
    fun findAllByUserOrderByPlayedAtDesc(user: User): List<UserHistory>
}