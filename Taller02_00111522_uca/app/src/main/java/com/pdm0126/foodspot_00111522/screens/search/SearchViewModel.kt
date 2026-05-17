package com.pdm0126.foodspot_00111522.screens.search

import androidx.lifecycle.ViewModel
import com.pdm0126.foodspot_00111522.data.repository.DummyFoodRepository
import com.pdm0126.foodspot_00111522.data.repository.FoodRepository
import com.pdm0126.foodspot_00111522.model.Restaurant
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class SearchViewModel : ViewModel() {

    private val repository: FoodRepository = DummyFoodRepository()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _searchResults = MutableStateFlow<List<Restaurant>>(emptyList())
    val searchResults: StateFlow<List<Restaurant>> = _searchResults.asStateFlow()

    fun onQueryChanged(query: String) {
        _searchQuery.value = query

        if (query.isBlank()) {
            _searchResults.value = emptyList()
        } else {
            _searchResults.value = repository.searchRestaurants(query)
        }
    }
}