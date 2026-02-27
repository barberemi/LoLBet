package com.example.lolbet.di

import com.example.lolbet.data.local.UserLocalDataSource
import com.example.lolbet.data.local.UserLocalDataSourceMock
import com.example.lolbet.data.remote.UserRemoteDataSource
import com.example.lolbet.data.remote.UserRemoteDataSourceMock
import com.example.lolbet.data.repository.UserRepositoryImpl
import com.example.lolbet.domain.repository.UserRepository
import com.example.lolbet.domain.usecase.GetCurrentUser
import com.example.lolbet.viewmodel.UserViewModel

/**
 * Simple dependency injection container that provides all dependencies
 */
class AppContainer {
    
    // Data Sources
    private val userLocalDataSource: UserLocalDataSource by lazy {
        UserLocalDataSourceMock(com.example.lolbet.repository.UserRepository.getCurrentUser())
    }
    
    private val userRemoteDataSource: UserRemoteDataSource by lazy {
        UserRemoteDataSourceMock()
    }
    
    // Repositories
    val userRepository: UserRepository by lazy {
        UserRepositoryImpl(userLocalDataSource, userRemoteDataSource)
    }
    
    // Use Cases
    val getCurrentUser: GetCurrentUser by lazy {
        GetCurrentUser.create(userRepository)
    }
    
    // ViewModels
    val userViewModel: UserViewModel by lazy {
        UserViewModel()
    }
    
    companion object {
        // Singleton instance
        val instance: AppContainer by lazy { AppContainer() }
    }
}