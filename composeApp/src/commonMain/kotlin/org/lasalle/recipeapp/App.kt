package org.lasalle.recipeapp

import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.lasalle.recipeapp.ui.HomeScreenRoute
import org.lasalle.recipeapp.ui.LoginScreenRoute
import org.lasalle.recipeapp.ui.RecipeTheme
import org.lasalle.recipeapp.ui.RegisterScreenRoute
import org.lasalle.recipeapp.ui.screeens.auth.LoginScreen
import org.lasalle.recipeapp.ui.screeens.auth.RegisterScreen
import org.lasalle.recipeapp.ui.screeens.home.HomeScreen


@Composable
@Preview
fun App() {
    RecipeTheme {
        val navController = rememberNavController()
        NavHost(
            navController = navController,
            startDestination = RegisterScreenRoute
        ){
            composable<RegisterScreenRoute> {
                RegisterScreen(
                    navController
                )
            }
            composable<LoginScreenRoute> {
                RegisterScreen(
                    navController
                )
            }
            composable<HomeScreenRoute> {
                HomeScreen(
                    navController
                )
            }
        }
    }
}