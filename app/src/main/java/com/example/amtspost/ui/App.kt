package com.example.amtspost.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.amtspost.ui.analysis.AnalysisScreen
import com.example.amtspost.ui.detail.DetailScreen
import com.example.amtspost.ui.home.HomeScreen
import com.example.amtspost.ui.login.LoginScreen
import com.example.amtspost.ui.scan.ScanScreen
import com.example.amtspost.ui.settings.SettingsScreen
import kotlinx.serialization.Serializable

@Composable
fun App() {
    val navController = rememberNavController()
    NavHost (
        navController = navController,
        startDestination = Login
    ) {
        composable<Login> { LoginScreen(navController) }
        composable<Home> { HomeScreen(navController) }
        composable<Scan> { ScanScreen(navController) }
        composable<Analysis> { AnalysisScreen(navController) }
        composable<Detail> { DetailScreen() }
        composable<Settings> { SettingsScreen() }
    }
}

@Serializable
object Login

@Serializable
object Home

@Serializable
object Scan

@Serializable
object Analysis

@Serializable
object Detail

@Serializable
object Settings