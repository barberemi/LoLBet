package com.example.lolbet.data.local

import com.example.lolbet.domain.model.User

class UserLocalDataSourceMock(
    private var cachedUser: User? = null
) : UserLocalDataSource {

    override suspend fun getCurrentUser(): User {
        return cachedUser ?: throw IllegalStateException("Local cache is empty")
    }

    override suspend fun saveUser(user: User) {
        cachedUser = user
    }

    override suspend fun clearUser() {
        cachedUser = null
    }
}

