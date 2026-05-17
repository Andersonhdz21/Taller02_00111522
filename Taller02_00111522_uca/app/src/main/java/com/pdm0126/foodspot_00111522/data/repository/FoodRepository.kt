package com.pdm0126.foodspot_00111522.data.repository

import com.pdm0126.foodspot_00111522.model.Restaurant

interface FoodRepository {
    fun getAllRestaurants(): List<Restaurant>
    fun getRestaurantById(id: Int): Restaurant?
    fun searchRestaurants(query: String): List<Restaurant>
}