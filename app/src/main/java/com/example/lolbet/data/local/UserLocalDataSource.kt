package com.example.lolbet.data.local

import com.example.lolbet.domain.model.User

interface UserLocalDataSource {
    suspend fun getCurrentUser(): User
    suspend fun saveUser(user: User)
    suspend fun clearUser()
}