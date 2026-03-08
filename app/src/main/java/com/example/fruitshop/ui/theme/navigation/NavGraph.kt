package com.example.fruitshop.ui.theme.navigation

import androidx.compose.foundation.clickable
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.fruitshop.ui.theme.login.LoginViewModel
import com.example.fruitshop.ui.theme.login.LoginScreen
import com.example.fruitshop.ui.theme.login.SignUpScreen
@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            val viewModel: LoginViewModel = viewModel()
            LoginScreen(
                viewModel = viewModel,
                onSignUpClick = {
                    navController.navigate("signup") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onLoginSuccess = {
                    navController.navigate("home") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }

        composable("signup") {

            SignUpScreen(onLoginClick = {
                navController.navigate("login") {
                    popUpTo("signup") { inclusive = true }
                }
            })


            composable("home") {
                Text("Asosiy Sahifa (Home)")
            }
        }
    }
}































