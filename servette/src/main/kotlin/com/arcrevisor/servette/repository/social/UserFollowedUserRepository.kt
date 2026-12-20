package com.arcrevisor.servette.repository.social

import com.arcrevisor.servette.model.auth.User
import com.arcrevisor.servette.model.social.UserFollowedUser
import com.arcrevisor.servette.model.social.UserFollowedUserId
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface UserFollowedUserRepository : JpaRepository<UserFollowedUser, UserFollowedUserId> {
    @EntityGraph(attributePaths = ["followedUser"])
    fun findAllByUser(user: User): List<UserFollowedUser>

    @EntityGraph(attributePaths = ["user"])
    fun findAllByFollowedUser(followedUser: User): List<UserFollowedUser>
}