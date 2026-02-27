package com.example.lolbet.presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.lolbet.domain.model.Bet
import com.example.lolbet.domain.model.BetForEnum
import com.example.lolbet.domain.model.BetStatusEnum
import com.example.lolbet.domain.model.Player
import com.example.lolbet.repository.PlayerRepository
import com.example.lolbet.repository.UserRepository

class PlayerViewModel : ViewModel() {
    private val _players = MutableLiveData<List<Player>>(PlayerRepository.getAllPlayers())
    val players: LiveData<List<Player>> = _players

    fun placeBet(playerToUpdate: Player, isWinBet: Boolean) {
        val currentList = _players.value ?: return

        val updatedPlayer = playerToUpdate.copy(
            hasOnlineBet = true,
            nbWonBets = if (isWinBet) playerToUpdate.nbWonBets + 1 else playerToUpdate.nbWonBets,
            nbLostBets = if (!isWinBet) playerToUpdate.nbLostBets + 1 else playerToUpdate.nbLostBets
        )

        PlayerRepository.updatePlayer(updatedPlayer)

        val betForUser = Bet(
            id = (100..999).random(),
            player = updatedPlayer,
            nbWinningBets = updatedPlayer.nbWonBets,
            nbLosingBets = updatedPlayer.nbLostBets,
            status = BetStatusEnum.PENDING,
            date = System.currentTimeMillis(),
            hasBetFor = if (isWinBet) BetForEnum.PLAYER_WINNING else BetForEnum.PLAYER_LOSING,
        )
        UserRepository.addBetToUser(betForUser)

        val newList = currentList.map {
            if (it.id == updatedPlayer.id) updatedPlayer else it
        }
        _players.value = newList
    }
}

