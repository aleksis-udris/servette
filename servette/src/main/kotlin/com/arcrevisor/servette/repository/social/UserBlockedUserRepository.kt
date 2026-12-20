package com.arcrevisor.servette.repository.social

import com.arcrevisor.servette.model.auth.User
import com.arcrevisor.servette.model.social.UserBlockedUser
import com.arcrevisor.servette.model.social.UserBlockedUserId
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface UserBlockedUserRepository : JpaRepository<UserBlockedUser, UserBlockedUserId> {
    @EntityGraph(attributePaths = ["blockedUser"])
    fun findAllByUser(user: User): List<UserBlockedUser>
}