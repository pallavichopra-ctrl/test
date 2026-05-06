package com.grocery.compare.repository

import com.grocery.compare.models.GroceryItem
import com.grocery.compare.models.Platform
import com.grocery.compare.models.PlatformPrice
import kotlinx.coroutines.delay
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.random.Random

@Singleton
class GroceryRepository @Inject constructor() {

    // Simulated grocery database with realistic Indian grocery prices (INR)
    private val groceryDatabase = listOf(
        createItem(
            id = "rice_001",
            name = "Basmati Rice (Premium)",
            category = "Grains & Cereals",
            amazonPrice = 189.0, amazonOriginal = 220.0, amazonUnit = "1 kg",
            flipkartPrice = 195.0, flipkartOriginal = 210.0, flipkartUnit = "1 kg",
            bigbasketPrice = 179.0, bigbasketOriginal = 199.0, bigbasketUnit = "1 kg"
        ),
        createItem(
            id = "rice_002",
            name = "Sona Masoori Rice",
            category = "Grains & Cereals",
            amazonPrice = 69.0, amazonOriginal = 80.0, amazonUnit = "1 kg",
            flipkartPrice = 72.0, flipkartOriginal = 80.0, flipkartUnit = "1 kg",
            bigbasketPrice = 65.0, bigbasketOriginal = 75.0, bigbasketUnit = "1 kg"
        ),
        createItem(
            id = "wheat_001",
            name = "Whole Wheat Flour (Atta)",
            category = "Grains & Cereals",
            amazonPrice = 52.0, amazonOriginal = 60.0, amazonUnit = "1 kg",
            flipkartPrice = 55.0, flipkartOriginal = 62.0, flipkartUnit = "1 kg",
            bigbasketPrice = 49.0, bigbasketOriginal = 58.0, bigbasketUnit = "1 kg"
        ),
        createItem(
            id = "dal_001",
            name = "Toor Dal (Arhar)",
            category = "Pulses & Lentils",
            amazonPrice = 145.0, amazonOriginal = 160.0, amazonUnit = "1 kg",
            flipkartPrice = 138.0, flipkartOriginal = 155.0, flipkartUnit = "1 kg",
            bigbasketPrice = 142.0, bigbasketOriginal = 158.0, bigbasketUnit = "1 kg"
        ),
        createItem(
            id = "dal_002",
            name = "Moong Dal (Split)",
            category = "Pulses & Lentils",
            amazonPrice = 120.0, amazonOriginal = 135.0, amazonUnit = "1 kg",
            flipkartPrice = 115.0, flipkartOriginal = 130.0, flipkartUnit = "1 kg",
            bigbasketPrice = 118.0, bigbasketOriginal = 132.0, bigbasketUnit = "1 kg"
        ),
        createItem(
            id = "oil_001",
            name = "Refined Sunflower Oil",
            category = "Oils & Ghee",
            amazonPrice = 135.0, amazonOriginal = 155.0, amazonUnit = "1 L",
            flipkartPrice = 140.0, flipkartOriginal = 160.0, flipkartUnit = "1 L",
            bigbasketPrice = 129.0, bigbasketOriginal = 149.0, bigbasketUnit = "1 L"
        ),
        createItem(
            id = "oil_002",
            name = "Pure Cow Ghee",
            category = "Oils & Ghee",
            amazonPrice = 549.0, amazonOriginal = 620.0, amazonUnit = "500 g",
            flipkartPrice = 529.0, flipkartOriginal = 600.0, flipkartUnit = "500 g",
            bigbasketPrice = 499.0, bigbasketOriginal = 580.0, bigbasketUnit = "500 g"
        ),
        createItem(
            id = "milk_001",
            name = "Full Cream Milk",
            category = "Dairy & Eggs",
            amazonPrice = 30.0, amazonOriginal = 30.0, amazonUnit = "500 ml",
            flipkartPrice = 28.0, flipkartOriginal = 30.0, flipkartUnit = "500 ml",
            bigbasketPrice = 29.0, bigbasketOriginal = 30.0, bigbasketUnit = "500 ml"
        ),
        createItem(
            id = "eggs_001",
            name = "Farm Fresh Eggs",
            category = "Dairy & Eggs",
            amazonPrice = 89.0, amazonOriginal = 99.0, amazonUnit = "12 pcs",
            flipkartPrice = 85.0, flipkartOriginal = 95.0, flipkartUnit = "12 pcs",
            bigbasketPrice = 84.0, bigbasketOriginal = 96.0, bigbasketUnit = "12 pcs"
        ),
        createItem(
            id = "sugar_001",
            name = "Refined Sugar",
            category = "Sugar & Salt",
            amazonPrice = 48.0, amazonOriginal = 55.0, amazonUnit = "1 kg",
            flipkartPrice = 45.0, flipkartOriginal = 52.0, flipkartUnit = "1 kg",
            bigbasketPrice = 46.0, bigbasketOriginal = 53.0, bigbasketUnit = "1 kg"
        ),
        createItem(
            id = "salt_001",
            name = "Iodized Table Salt",
            category = "Sugar & Salt",
            amazonPrice = 22.0, amazonOriginal = 25.0, amazonUnit = "1 kg",
            flipkartPrice = 20.0, flipkartOriginal = 24.0, flipkartUnit = "1 kg",
            bigbasketPrice = 19.0, bigbasketOriginal = 22.0, bigbasketUnit = "1 kg"
        ),
        createItem(
            id = "tomato_001",
            name = "Fresh Tomatoes",
            category = "Vegetables",
            amazonPrice = 35.0, amazonOriginal = 40.0, amazonUnit = "500 g",
            flipkartPrice = 32.0, flipkartOriginal = 38.0, flipkartUnit = "500 g",
            bigbasketPrice = 30.0, bigbasketOriginal = 36.0, bigbasketUnit = "500 g"
        ),
        createItem(
            id = "onion_001",
            name = "Red Onions",
            category = "Vegetables",
            amazonPrice = 42.0, amazonOriginal = 50.0, amazonUnit = "1 kg",
            flipkartPrice = 38.0, flipkartOriginal = 45.0, flipkartUnit = "1 kg",
            bigbasketPrice = 36.0, bigbasketOriginal = 44.0, bigbasketUnit = "1 kg"
        ),
        createItem(
            id = "potato_001",
            name = "Fresh Potatoes",
            category = "Vegetables",
            amazonPrice = 32.0, amazonOriginal = 38.0, amazonUnit = "1 kg",
            flipkartPrice = 29.0, flipkartOriginal = 35.0, flipkartUnit = "1 kg",
            bigbasketPrice = 28.0, bigbasketOriginal = 34.0, bigbasketUnit = "1 kg"
        ),
        createItem(
            id = "banana_001",
            name = "Cavendish Bananas",
            category = "Fruits",
            amazonPrice = 45.0, amazonOriginal = 52.0, amazonUnit = "6 pcs",
            flipkartPrice = 42.0, flipkartOriginal = 48.0, flipkartUnit = "6 pcs",
            bigbasketPrice = 40.0, bigbasketOriginal = 46.0, bigbasketUnit = "6 pcs"
        ),
        createItem(
            id = "apple_001",
            name = "Shimla Apples",
            category = "Fruits",
            amazonPrice = 149.0, amazonOriginal = 179.0, amazonUnit = "4 pcs",
            flipkartPrice = 145.0, flipkartOriginal = 169.0, flipkartUnit = "4 pcs",
            bigbasketPrice = 139.0, bigbasketOriginal = 165.0, bigbasketUnit = "4 pcs"
        ),
        createItem(
            id = "tea_001",
            name = "Tata Tea Premium",
            category = "Beverages",
            amazonPrice = 215.0, amazonOriginal = 250.0, amazonUnit = "500 g",
            flipkartPrice = 210.0, flipkartOriginal = 245.0, flipkartUnit = "500 g",
            bigbasketPrice = 205.0, bigbasketOriginal = 240.0, bigbasketUnit = "500 g"
        ),
        createItem(
            id = "coffee_001",
            name = "Nescafe Classic Coffee",
            category = "Beverages",
            amazonPrice = 299.0, amazonOriginal = 349.0, amazonUnit = "200 g",
            flipkartPrice = 289.0, flipkartOriginal = 339.0, flipkartUnit = "200 g",
            bigbasketPrice = 279.0, bigbasketOriginal = 329.0, bigbasketUnit = "200 g"
        ),
        createItem(
            id = "biscuit_001",
            name = "Parle-G Biscuits",
            category = "Snacks",
            amazonPrice = 35.0, amazonOriginal = 40.0, amazonUnit = "800 g",
            flipkartPrice = 33.0, flipkartOriginal = 38.0, flipkartUnit = "800 g",
            bigbasketPrice = 32.0, bigbasketOriginal = 37.0, bigbasketUnit = "800 g"
        ),
        createItem(
            id = "soap_001",
            name = "Dove Body Soap",
            category = "Personal Care",
            amazonPrice = 79.0, amazonOriginal = 95.0, amazonUnit = "100 g",
            flipkartPrice = 75.0, flipkartOriginal = 90.0, flipkartUnit = "100 g",
            bigbasketPrice = 72.0, bigbasketOriginal = 88.0, bigbasketUnit = "100 g"
        ),
        createItem(
            id = "shampoo_001",
            name = "Head & Shoulders Shampoo",
            category = "Personal Care",
            amazonPrice = 339.0, amazonOriginal = 399.0, amazonUnit = "340 ml",
            flipkartPrice = 319.0, flipkartOriginal = 379.0, flipkartUnit = "340 ml",
            bigbasketPrice = 299.0, bigbasketOriginal = 360.0, bigbasketUnit = "340 ml"
        ),
        createItem(
            id = "detergent_001",
            name = "Surf Excel Easy Wash",
            category = "Household",
            amazonPrice = 185.0, amazonOriginal = 215.0, amazonUnit = "1 kg",
            flipkartPrice = 179.0, flipkartOriginal = 209.0, flipkartUnit = "1 kg",
            bigbasketPrice = 175.0, bigbasketOriginal = 205.0, bigbasketUnit = "1 kg"
        ),
        createItem(
            id = "noodles_001",
            name = "Maggi 2-Minute Noodles",
            category = "Instant Foods",
            amazonPrice = 62.0, amazonOriginal = 72.0, amazonUnit = "4 packs",
            flipkartPrice = 59.0, flipkartOriginal = 68.0, flipkartUnit = "4 packs",
            bigbasketPrice = 58.0, bigbasketOriginal = 66.0, bigbasketUnit = "4 packs"
        ),
        createItem(
            id = "paneer_001",
            name = "Fresh Paneer",
            category = "Dairy & Eggs",
            amazonPrice = 85.0, amazonOriginal = 99.0, amazonUnit = "200 g",
            flipkartPrice = 80.0, flipkartOriginal = 95.0, flipkartUnit = "200 g",
            bigbasketPrice = 78.0, bigbasketOriginal = 92.0, bigbasketUnit = "200 g"
        ),
        createItem(
            id = "curd_001",
            name = "Amul Dahi",
            category = "Dairy & Eggs",
            amazonPrice = 55.0, amazonOriginal = 62.0, amazonUnit = "400 g",
            flipkartPrice = 52.0, flipkartOriginal = 60.0, flipkartUnit = "400 g",
            bigbasketPrice = 50.0, bigbasketOriginal = 58.0, bigbasketUnit = "400 g"
        ),
        createItem(
            id = "ginger_001",
            name = "Fresh Ginger",
            category = "Vegetables",
            amazonPrice = 28.0, amazonOriginal = 35.0, amazonUnit = "200 g",
            flipkartPrice = null, flipkartUnit = "200 g",
            bigbasketPrice = 25.0, bigbasketOriginal = 32.0, bigbasketUnit = "200 g"
        ),
        createItem(
            id = "garlic_001",
            name = "Fresh Garlic",
            category = "Vegetables",
            amazonPrice = 35.0, amazonOriginal = 42.0, amazonUnit = "200 g",
            flipkartPrice = 32.0, flipkartOriginal = 38.0, flipkartUnit = "200 g",
            bigbasketPrice = 30.0, bigbasketOriginal = 36.0, bigbasketUnit = "200 g"
        ),
        createItem(
            id = "spinach_001",
            name = "Fresh Spinach (Palak)",
            category = "Vegetables",
            amazonPrice = 25.0, amazonOriginal = 30.0, amazonUnit = "250 g",
            flipkartPrice = null, flipkartUnit = "250 g",
            bigbasketPrice = 22.0, bigbasketOriginal = 28.0, bigbasketUnit = "250 g"
        ),
        createItem(
            id = "bread_001",
            name = "Brown Bread",
            category = "Bakery",
            amazonPrice = 45.0, amazonOriginal = 52.0, amazonUnit = "400 g",
            flipkartPrice = 42.0, flipkartOriginal = 49.0, flipkartUnit = "400 g",
            bigbasketPrice = 40.0, bigbasketOriginal = 47.0, bigbasketUnit = "400 g"
        ),
        createItem(
            id = "butter_001",
            name = "Amul Butter",
            category = "Dairy & Eggs",
            amazonPrice = 59.0, amazonOriginal = 68.0, amazonUnit = "100 g",
            flipkartPrice = 56.0, flipkartOriginal = 65.0, flipkartUnit = "100 g",
            bigbasketPrice = 54.0, bigbasketOriginal = 63.0, bigbasketUnit = "100 g"
        )
    )

    private fun createItem(
        id: String,
        name: String,
        category: String,
        amazonPrice: Double,
        amazonOriginal: Double = amazonPrice,
        amazonUnit: String = "1 kg",
        amazonDelivery: String = "Tomorrow",
        flipkartPrice: Double?,
        flipkartOriginal: Double = flipkartPrice ?: 0.0,
        flipkartUnit: String = "1 kg",
        flipkartDelivery: String = "2 days",
        bigbasketPrice: Double,
        bigbasketOriginal: Double = bigbasketPrice,
        bigbasketUnit: String = "1 kg",
        bigbasketDelivery: String = "Today"
    ): GroceryItem {
        val prices = mutableListOf(
            PlatformPrice(
                platform = Platform.AMAZON,
                price = amazonPrice,
                originalPrice = amazonOriginal,
                unit = amazonUnit,
                isAvailable = true,
                deliveryTime = amazonDelivery
            ),
            PlatformPrice(
                platform = Platform.BIGBASKET,
                price = bigbasketPrice,
                originalPrice = bigbasketOriginal,
                unit = bigbasketUnit,
                isAvailable = true,
                deliveryTime = bigbasketDelivery
            )
        )

        if (flipkartPrice != null) {
            prices.add(
                1,
                PlatformPrice(
                    platform = Platform.FLIPKART,
                    price = flipkartPrice,
                    originalPrice = flipkartOriginal,
                    unit = flipkartUnit,
                    isAvailable = true,
                    deliveryTime = flipkartDelivery
                )
            )
        } else {
            prices.add(
                1,
                PlatformPrice(
                    platform = Platform.FLIPKART,
                    price = 0.0,
                    unit = flipkartUnit,
                    isAvailable = false,
                    deliveryTime = ""
                )
            )
        }

        return GroceryItem(id = id, name = name, category = category, prices = prices)
    }

    suspend fun searchGroceries(query: String): List<GroceryItem> {
        // Simulate network delay
        delay(800)
        if (query.isBlank()) return emptyList()

        val normalizedQuery = query.lowercase().trim()
        return groceryDatabase.filter { item ->
            item.name.lowercase().contains(normalizedQuery) ||
                item.category.lowercase().contains(normalizedQuery)
        }
    }

    suspend fun getCategories(): List<String> {
        delay(300)
        return groceryDatabase.map { it.category }.distinct().sorted()
    }

    suspend fun getItemsByCategory(category: String): List<GroceryItem> {
        delay(500)
        return groceryDatabase.filter { it.category == category }
    }

    suspend fun getItemById(id: String): GroceryItem? {
        delay(200)
        return groceryDatabase.find { it.id == id }
    }

    fun getPopularSearches(): List<String> = listOf(
        "Rice", "Dal", "Oil", "Milk", "Eggs",
        "Tomato", "Onion", "Atta", "Sugar", "Tea"
    )
}
