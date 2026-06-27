package com.example.labo6pdm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.labo6pdm.ui.screens.MealScreen
import com.example.labo6pdm.ui.theme.Labo6PDMTheme
import com.example.labo6pdm.ui.viewmodel.MealViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: MealViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Labo6PDMTheme {
                MealScreen(viewModel = viewModel)
            }
        }
    }
}