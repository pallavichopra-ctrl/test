package com.grocery.compare.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.grocery.compare.ui.screens.DetailScreen
import com.grocery.compare.ui.screens.HomeScreen
import com.grocery.compare.viewmodel.GroceryViewModel

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object Detail : Screen("detail")
}

@Composable
fun GroceryNavGraph(
    navController: NavHostController = rememberNavController(),
    viewModel: GroceryViewModel = hiltViewModel()
) {
    val selectedItem by viewModel.selectedItem.collectAsState()

    NavHost(navController = navController, startDestination = Screen.Home.route) {
        composable(Screen.Home.route) {
            HomeScreen(
                viewModel = viewModel,
                onItemClick = { item ->
                    viewModel.selectItem(item)
                    navController.navigate(Screen.Detail.route)
                }
            )
        }
        composable(Screen.Detail.route) {
            selectedItem?.let { item ->
                DetailScreen(
                    item = item,
                    onBackClick = {
                        viewModel.clearSelectedItem()
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}
