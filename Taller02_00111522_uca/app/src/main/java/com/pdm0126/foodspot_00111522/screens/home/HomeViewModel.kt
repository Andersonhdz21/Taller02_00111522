package com.pdm0126.foodspot_00111522.screens.home

import androidx.lifecycle.ViewModel
import com.pdm0126.foodspot_00111522.data.repository.DummyFoodRepository
import com.pdm0126.foodspot_00111522.data.repository.FoodRepository
import com.pdm0126.foodspot_00111522.model.Restaurant
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class HomeViewModel : ViewModel() {

    private val repository: FoodRepository = DummyFoodRepository()

    private val _categorizedRestaurants = MutableStateFlow<Map<String, List<Restaurant>>>(emptyMap())
    val categorizedRestaurants: StateFlow<Map<String, List<Restaurant>>> = _categorizedRestaurants.asStateFlow()

    init {
        loadAndCategorizeRestaurants()
    }

    private fun loadAndCategorizeRestaurants() {
        val allRestaurants = repository.getAllRestaurants()
        val grouped = mutableMapOf<String, MutableList<Restaurant>>()

        allRestaurants.forEach { restaurant ->
            restaurant.categories.forEach { category ->
                if (!grouped.containsKey(category)) {
                    grouped[category] = mutableListOf()
                }
                grouped[category]?.add(restaurant)
            }
        }

        _categorizedRestaurants.value = grouped
    }
}