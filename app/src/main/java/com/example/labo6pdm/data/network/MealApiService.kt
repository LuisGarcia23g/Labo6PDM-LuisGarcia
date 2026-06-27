package com.example.labo6pdm.data.network

import com.example.labo6pdm.data.model.MealResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface MealApiService {
    @GET("search.php")
    suspend fun getMeals(
        @Query("s") query: String = ""
    ): MealResponse
}
