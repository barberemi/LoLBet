package com.example.lolbet.presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lolbet.domain.model.Rank
import com.example.lolbet.domain.model.User
import com.example.lolbet.domain.usecase.GetCurrentUser
import com.example.lolbet.repository.PlayerRepository
import com.example.lolbet.repository.RankRepository
import kotlinx.coroutines.launch

class UserViewModel(
    private val getCurrentUser: GetCurrentUser
) : ViewModel() {
    
    private val _userData = MutableLiveData<User>()
    val userData: LiveData<User> get() = _userData

    init {
        loadUserData()
    }

    private fun loadUserData() {
        viewModelScope.launch {
            try {
                val user = getCurrentUser()
                _userData.value = user
            } catch (e: Exception) {
                // Handle error
            }
        }
    }

    fun getRank(rps: Int): Rank? {
        return RankRepository.getRankByRps(rps)
    }

    fun getRpsNextRank(rps: Int): Rank? {
        return RankRepository.getNextRank(rps)
    }

    fun refresh() {
        viewModelScope.launch {
            try {
                val user = getCurrentUser()
                
                // Refresh each bet's player data
                val refreshedBets = user.bets.map { bet ->
                    if (bet.player != null) {
                        val freshPlayer = PlayerRepository.getPlayerByName(bet.player.name)
                        bet.copy(player = freshPlayer ?: bet.player)
                    } else {
                        bet
                    }
                }

                _userData.value = user.copy(bets = refreshedBets)
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
}