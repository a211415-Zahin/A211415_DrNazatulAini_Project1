package com.example.a211415_drnazatulaini_project1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.a211415_drnazatulaini_project1.ui.theme.A211415_DrNazatulAini_Project1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            A211415_DrNazatulAini_Project1Theme {
                val navController = rememberNavController()
                val viewModel: AppViewModel = viewModel()

                NavHost(navController = navController, startDestination = "home_screen") {
                    composable("home_screen") {
                        MainScreen(navController)
                    }
                    composable(
                        route = "subcategory_screen/{categoryName}",
                        arguments = listOf(navArgument("categoryName") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val categoryName = backStackEntry.arguments?.getString("categoryName") ?: ""
                        SubcategoryScreen(navController, categoryName)
                    }
                    composable(
                        route = "product_screen/{itemName}",
                        arguments = listOf(navArgument("itemName") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val itemName = backStackEntry.arguments?.getString("itemName") ?: ""
                        ProductScreen(navController, itemName, viewModel)
                    }
                    composable("cart_screen") {
                        CartScreen(navController, viewModel)
                    }
                    composable("profile_screen") {
                        ProfileScreen(navController)
                    }
                }
            }
        }
    }
}