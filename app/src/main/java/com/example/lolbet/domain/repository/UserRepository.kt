package com.example.lolbet.domain.repository

import com.example.lolbet.domain.model.User
import com.example.lolbet.domain.model.Bet

interface UserRepository {
    suspend fun getCurrentUser(): User
    suspend fun addBetToUser(newBet: Bet)
    suspend fun refreshUserData()
}