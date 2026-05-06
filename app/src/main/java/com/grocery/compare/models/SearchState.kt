package com.grocery.compare.models

sealed class SearchState {
    data object Idle : SearchState()
    data object Loading : SearchState()
    data class Success(val items: List<GroceryItem>) : SearchState()
    data class Error(val message: String) : SearchState()
}

data class FilterOptions(
    val selectedPlatforms: Set<Platform> = Platform.entries.toSet(),
    val sortBy: SortOption = SortOption.LOWEST_PRICE,
    val maxPrice: Double? = null,
    val onlyAvailable: Boolean = true
)

enum class SortOption(val label: String) {
    LOWEST_PRICE("Lowest Price"),
    HIGHEST_SAVINGS("Highest Savings"),
    NAME_ASC("Name A-Z"),
    NAME_DESC("Name Z-A")
}
