package com.arcrevisor.servette.repository.social

import com.arcrevisor.servette.model.auth.User
import com.arcrevisor.servette.model.social.UserFriendId
import com.arcrevisor.servette.model.social.UserFriendship
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface UserFriendshipRepository : JpaRepository<UserFriendship, UserFriendId> {
    @EntityGraph(attributePaths = ["user", "friend"])
    fun findAllByUserOrFriend(user: User, friend: User): List<UserFriendship>
}