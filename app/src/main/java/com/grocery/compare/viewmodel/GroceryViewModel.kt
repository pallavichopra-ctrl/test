package com.grocery.compare.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.grocery.compare.models.FilterOptions
import com.grocery.compare.models.GroceryItem
import com.grocery.compare.models.SearchState
import com.grocery.compare.models.SortOption
import com.grocery.compare.repository.GroceryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.launch
import javax.inject.Inject

@OptIn(FlowPreview::class)
@HiltViewModel
class GroceryViewModel @Inject constructor(
    private val repository: GroceryRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _searchState = MutableStateFlow<SearchState>(SearchState.Idle)
    val searchState: StateFlow<SearchState> = _searchState.asStateFlow()

    private val _selectedItem = MutableStateFlow<GroceryItem?>(null)
    val selectedItem: StateFlow<GroceryItem?> = _selectedItem.asStateFlow()

    private val _filterOptions = MutableStateFlow(FilterOptions())
    val filterOptions: StateFlow<FilterOptions> = _filterOptions.asStateFlow()

    private val _categories = MutableStateFlow<List<String>>(emptyList())
    val categories: StateFlow<List<String>> = _categories.asStateFlow()

    val popularSearches: List<String> = repository.getPopularSearches()

    private var rawResults: List<GroceryItem> = emptyList()

    init {
        loadCategories()
        observeSearchQuery()
    }

    private fun loadCategories() {
        viewModelScope.launch {
            _categories.value = repository.getCategories()
        }
    }

    private fun observeSearchQuery() {
        viewModelScope.launch {
            _searchQuery
                .debounce(400)
                .distinctUntilChanged()
                .collect { query ->
                    if (query.isBlank()) {
                        _searchState.value = SearchState.Idle
                        rawResults = emptyList()
                    } else {
                        performSearch(query)
                    }
                }
        }
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
        if (query.isBlank()) {
            _searchState.value = SearchState.Idle
            rawResults = emptyList()
        }
    }

    fun searchByCategory(category: String) {
        viewModelScope.launch {
            _searchState.value = SearchState.Loading
            try {
                rawResults = repository.getItemsByCategory(category)
                _searchState.value = SearchState.Success(applyFilters(rawResults))
            } catch (e: Exception) {
                _searchState.value = SearchState.Error("Failed to load category: ${e.message}")
            }
        }
    }

    private suspend fun performSearch(query: String) {
        _searchState.value = SearchState.Loading
        try {
            rawResults = repository.searchGroceries(query)
            _searchState.value = SearchState.Success(applyFilters(rawResults))
        } catch (e: Exception) {
            _searchState.value = SearchState.Error("Search failed: ${e.message}")
        }
    }

    fun selectItem(item: GroceryItem) {
        _selectedItem.value = item
    }

    fun clearSelectedItem() {
        _selectedItem.value = null
    }

    fun updateSortOption(sortOption: SortOption) {
        _filterOptions.value = _filterOptions.value.copy(sortBy = sortOption)
        applyAndUpdateResults()
    }

    fun updateFilterOptions(options: FilterOptions) {
        _filterOptions.value = options
        applyAndUpdateResults()
    }

    private fun applyAndUpdateResults() {
        val current = _searchState.value
        if (current is SearchState.Success) {
            _searchState.value = SearchState.Success(applyFilters(rawResults))
        }
    }

    private fun applyFilters(items: List<GroceryItem>): List<GroceryItem> {
        val options = _filterOptions.value
        var filtered = items

        if (options.onlyAvailable) {
            filtered = filtered.filter { item ->
                item.prices.any { it.isAvailable }
            }
        }

        filtered = filtered.filter { item ->
            item.prices.any { price ->
                price.platform in options.selectedPlatforms && price.isAvailable
            }
        }

        options.maxPrice?.let { max ->
            filtered = filtered.filter { item ->
                item.lowestPrice?.price?.let { it <= max } ?: false
            }
        }

        return when (options.sortBy) {
            SortOption.LOWEST_PRICE -> filtered.sortedBy { it.lowestPrice?.price ?: Double.MAX_VALUE }
            SortOption.HIGHEST_SAVINGS -> filtered.sortedByDescending { it.savingsAmount }
            SortOption.NAME_ASC -> filtered.sortedBy { it.name }
            SortOption.NAME_DESC -> filtered.sortedByDescending { it.name }
        }
    }

    fun clearSearch() {
        _searchQuery.value = ""
        _searchState.value = SearchState.Idle
        rawResults = emptyList()
    }
}
