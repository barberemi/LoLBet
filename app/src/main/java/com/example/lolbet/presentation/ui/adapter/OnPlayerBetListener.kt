package com.example.lolbet.adapter

import com.example.lolbet.domain.model.Player

interface OnPlayerBetListener {
    fun onBetClick(player: Player, isWinBet: Boolean)
}