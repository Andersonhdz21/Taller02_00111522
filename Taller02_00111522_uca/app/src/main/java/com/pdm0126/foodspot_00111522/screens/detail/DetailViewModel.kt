package com.pdm0126.foodspot_00111522.screens.detail

import androidx.lifecycle.ViewModel
import com.pdm0126.foodspot_00111522.data.repository.DummyFoodRepository
import com.pdm0126.foodspot_00111522.data.repository.FoodRepository
import com.pdm0126.foodspot_00111522.model.Restaurant
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class DetailViewModel : ViewModel() {

    private val repository: FoodRepository = DummyFoodRepository()

    private val _selectedRestaurant = MutableStateFlow<Restaurant?>(null)
    val selectedRestaurant: StateFlow<Restaurant?> = _selectedRestaurant.asStateFlow()

    fun loadRestaurant(id: Int) {
        _selectedRestaurant.value = repository.getRestaurantById(id)
    }
}