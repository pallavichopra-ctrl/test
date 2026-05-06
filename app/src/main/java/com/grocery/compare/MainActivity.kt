package com.grocery.compare

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.grocery.compare.ui.navigation.GroceryNavGraph
import com.grocery.compare.ui.theme.GroceryPriceCompareTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GroceryPriceCompareTheme {
                GroceryNavGraph()
            }
        }
    }
}
