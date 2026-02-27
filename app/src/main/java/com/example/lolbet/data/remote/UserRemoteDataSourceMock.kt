package com.example.lolbet.data.remote

import com.example.lolbet.domain.model.Player
import com.example.lolbet.domain.model.User
import com.example.lolbet.repository.PlayerRepository
import com.example.lolbet.repository.UserRepository

class UserRemoteDataSourceMock : UserRemoteDataSource {
    override suspend fun getCurrentUser(): User {
        return UserRepository.getCurrentUser()
    }

    override suspend fun updateUser(user: User) {
        // For mock purposes, simply update the repository
        // In real implementation, this would call a backend API
    }

    override suspend fun getPlayerByName(playerName: String): Player? {
        return PlayerRepository.getPlayerByName(playerName)
    }
}

