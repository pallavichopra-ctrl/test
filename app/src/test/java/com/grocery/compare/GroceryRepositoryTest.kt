package com.grocery.compare

import com.grocery.compare.repository.GroceryRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class GroceryRepositoryTest {

    private lateinit var repository: GroceryRepository

    @Before
    fun setup() {
        repository = GroceryRepository()
    }

    @Test
    fun `search returns items matching query`() = runTest {
        val results = repository.searchGroceries("rice")
        assertTrue(results.isNotEmpty())
        assertTrue(results.all { it.name.lowercase().contains("rice") || it.category.lowercase().contains("rice") })
    }

    @Test
    fun `search with blank query returns empty list`() = runTest {
        val results = repository.searchGroceries("")
        assertTrue(results.isEmpty())
    }

    @Test
    fun `each item has prices for all three platforms`() = runTest {
        val results = repository.searchGroceries("rice")
        results.forEach { item ->
            assertEquals(3, item.prices.size)
        }
    }

    @Test
    fun `lowest price is correctly computed`() = runTest {
        val results = repository.searchGroceries("basmati")
        val item = results.firstOrNull()
        assertNotNull(item)
        item?.let {
            val lowest = it.lowestPrice
            assertNotNull(lowest)
            it.prices.filter { p -> p.isAvailable }.forEach { p ->
                assertTrue(p.price >= lowest!!.price)
            }
        }
    }

    @Test
    fun `categories list is non-empty`() = runTest {
        val categories = repository.getCategories()
        assertTrue(categories.isNotEmpty())
    }

    @Test
    fun `search by category returns correct items`() = runTest {
        val items = repository.getItemsByCategory("Dairy & Eggs")
        assertTrue(items.isNotEmpty())
        assertTrue(items.all { it.category == "Dairy & Eggs" })
    }
}
