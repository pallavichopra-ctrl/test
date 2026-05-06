package com.grocery.compare.models

data class GroceryItem(
    val id: String,
    val name: String,
    val category: String,
    val imageUrl: String = "",
    val prices: List<PlatformPrice>
) {
    val lowestPrice: PlatformPrice?
        get() = prices.filter { it.isAvailable }.minByOrNull { it.price }

    val highestPrice: PlatformPrice?
        get() = prices.filter { it.isAvailable }.maxByOrNull { it.price }

    val savingsAmount: Double
        get() {
            val low = lowestPrice?.price ?: return 0.0
            val high = highestPrice?.price ?: return 0.0
            return high - low
        }

    val savingsPercent: Int
        get() {
            val high = highestPrice?.price ?: return 0
            if (high == 0.0) return 0
            return ((savingsAmount / high) * 100).toInt()
        }
}

data class PlatformPrice(
    val platform: Platform,
    val price: Double,
    val originalPrice: Double = price,
    val unit: String = "1 kg",
    val isAvailable: Boolean = true,
    val deliveryTime: String = "",
    val discount: Int = 0,
    val productUrl: String = ""
) {
    val discountPercent: Int
        get() = if (originalPrice > 0 && originalPrice > price) {
            ((originalPrice - price) / originalPrice * 100).toInt()
        } else discount
}

enum class Platform(val displayName: String, val shortName: String) {
    AMAZON("Amazon Fresh", "Amazon"),
    FLIPKART("Flipkart Grocery", "Flipkart"),
    BIGBASKET("BigBasket", "BigBasket")
}
