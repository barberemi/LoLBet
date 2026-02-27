package com.example.lolbet.data.repository

import com.example.lolbet.data.local.UserLocalDataSource
import com.example.lolbet.data.remote.UserRemoteDataSource
import com.example.lolbet.domain.model.Bet
import com.example.lolbet.domain.model.User
import com.example.lolbet.domain.repository.UserRepository

class UserRepositoryImpl(
    private val localDataSource: UserLocalDataSource,
    private val remoteDataSource: UserRemoteDataSource
) : UserRepository {
    
    override suspend fun getCurrentUser(): User {
        // Try to get fresh data from remote first
        return try {
            val remoteUser = remoteDataSource.getCurrentUser()
            // Cache the remote data locally
            localDataSource.saveUser(remoteUser)
            remoteUser
        } catch (e: Exception) {
            // Fallback to local data if remote fails
            localDataSource.getCurrentUser()
        }
    }
    
    override suspend fun addBetToUser(newBet: Bet) {
        val currentUser = getCurrentUser()
        val updatedBets = currentUser.bets.toMutableList().apply {
            add(0, newBet)
        }
        val updatedUser = currentUser.copy(bets = updatedBets)
        
        // Update both local and remote
        localDataSource.saveUser(updatedUser)
        remoteDataSource.updateUser(updatedUser)
    }
    
    override suspend fun refreshUserData() {
        val currentUser = getCurrentUser()
        
        // Refresh each bet's player data
        val refreshedBets = currentUser.bets.map { bet ->
            if (bet.player != null) {
                val freshPlayer = remoteDataSource.getPlayerByName(bet.player.name)
                bet.copy(player = freshPlayer ?: bet.player)
            } else {
                bet
            }
        }
        
        val refreshedUser = currentUser.copy(bets = refreshedBets)
        localDataSource.saveUser(refreshedUser)
    }
}