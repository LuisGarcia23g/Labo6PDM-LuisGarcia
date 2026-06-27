package com.example.labo6pdm.ui.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.labo6pdm.data.model.Meal
import com.example.labo6pdm.data.network.RetrofitInstance
import kotlinx.coroutines.launch

sealed class MealState {
    object Loading : MealState()
    data class Success(val meals: List<Meal>) : MealState()
    data class Error(val message: String) : MealState()
}

class MealViewModel : ViewModel() {
    private val _state = mutableStateOf<MealState>(MealState.Loading)
    val state: State<MealState> = _state

    init {
        fetchMeals()
    }

    fun fetchMeals(query: String = "") {
        viewModelScope.launch {
            _state.value = MealState.Loading
            try {
                val response = RetrofitInstance.api.getMeals(query)
                if (response.meals != null) {
                    _state.value = MealState.Success(response.meals)
                } else {
                    _state.value = MealState.Error("No se encontraron recetas")
                }
            } catch (e: Exception) {
                _state.value = MealState.Error("Error al cargar datos: ${e.message}")
            }
        }
    }
}
