package com.example.lolbet.data.remote

import com.example.lolbet.domain.model.Player
import com.example.lolbet.domain.model.User

interface UserRemoteDataSource {
    suspend fun getCurrentUser(): User
    suspend fun updateUser(user: User)
    suspend fun getPlayerByName(playerName: String): Player?
}