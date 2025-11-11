package com.example.examen_app.components

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.examen_app.auth.LoginScreen
import com.example.examen_app.auth.SignupScreen

@Composable
fun AuthNavGraph(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") {
            LoginScreen(
                onNavigateToSignup = { navController.navigate("signup") },
                onLogin = { email, password -> /* Handle login */ },
                onForgotPassword = { /* Handle forgot password */ },
                onLoginWithFacebook = { /* Handle Facebook login */ },
                onLoginWithGoogle = { /* Handle Google login */ }
            )
        }

        composable("signup") {
            SignupScreen(
                onNavigateBack = { navController.popBackStack() },
                onSignup = { name, email, password, confirmPassword -> /* Handle signup */ },
                onLoginWithFacebook = { /* Handle Facebook signup */ },
                onLoginWithGoogle = { /* Handle Google signup */ }
            )
        }
    }
}
