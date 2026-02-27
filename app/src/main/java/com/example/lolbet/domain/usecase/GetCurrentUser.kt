package com.example.lolbet.domain.usecase

import com.example.lolbet.domain.model.User
import com.example.lolbet.domain.repository.UserRepository

class GetCurrentUser private constructor(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(): User {
        return userRepository.getCurrentUser()
    }

    companion object {
        fun create(userRepository: UserRepository): GetCurrentUser {
            return GetCurrentUser(userRepository)
        }
    }
}