package com.example.lolbet.presentation.ui.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.lolbet.R

class AuthActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_auth)

        // Tout le reste (navigation, logique) sera géré
        // à l'intérieur des fragments ou via le NavGraph
    }
}