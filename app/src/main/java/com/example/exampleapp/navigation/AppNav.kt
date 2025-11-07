package com.example.exampleapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.exampleapp.ui.screens.login.LoginScreen
import com.example.exampleapp.ui.screens.register.RegisterScreen
import com.example.exampleapp.ui.screens.home.HomeScreen
import com.example.exampleapp.ui.screens.device.DeviceRegisterScreen
import com.example.exampleapp.ui.screens.iot.IotScreen

@Composable
fun AppNav() {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = "login") {
        composable("login") { LoginScreen(nav) }
        composable("register") { RegisterScreen(nav) }
        composable("home") { HomeScreen(nav) }
        composable("device") { DeviceRegisterScreen() }
        composable("iot") { IotScreen() }
    }
}
