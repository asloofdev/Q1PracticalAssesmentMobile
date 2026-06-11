package com.example.practicalassesmentmobile.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.practicalassesmentmobile.screens.HomeScreen
import com.example.practicalassesmentmobile.screens.LoginScreen
import com.example.practicalassesmentmobile.screens.RegisterScreen
import androidx.navigation.compose.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.remember
import com.example.practicalassesmentmobile.data.AppDatabase

@Composable
fun AppNavigation() {

    val context = LocalContext.current
    val db = remember {
        androidx.room.Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "app_database"
        ).build()
    }
    val userDao = db.userDao()

    //navigation
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {

            LoginScreen(
                userDao = userDao,
                onLoginSuccess = { name ->
                    navController.navigate("home/$name") {
                        popUpTo("login") {
                            inclusive = true
                        }
                    }
                },

                onRegisterClick = {
                    navController.navigate("register")
                }
            )
        }

        composable("register") {

            RegisterScreen(
                userDao = userDao,
                onComplete = {
                    navController.popBackStack()
                },
                alreadyHaveAccount = {
                    navController.navigate("login")
                }
            )
        }

//        composable("home") {
//            HomeScreen()
//        }
        composable("home/{name}") { backStackEntry ->
            val name = backStackEntry.arguments?.getString("name") ?: ""
            HomeScreen(name = name)
        }
    }
}