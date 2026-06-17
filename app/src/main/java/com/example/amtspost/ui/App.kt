package com.example.amtspost.ui

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.amtspost.ui.analysis.AnalysisScreen
import com.example.amtspost.ui.detail.DetailScreen
import com.example.amtspost.ui.home.HomeScreen
import com.example.amtspost.ui.login.LoginScreen
import com.example.amtspost.ui.scan.ScanScreen
import com.example.amtspost.ui.settings.SettingsScreen
import com.example.amtspost.ui.start.StartScreen
import kotlinx.serialization.Serializable

@Composable
fun App() {
    val navController = rememberNavController()
    NavHost (
        navController = navController,
        startDestination = Start
    ) {
        composable<Start> { StartScreen(navController) }
        composable<Login> { LoginScreen(navController) }
        composable<Home> { HomeScreen(navController, viewModel()) }
        composable<Scan> { ScanScreen(navController) }
        composable<Analysis> { AnalysisScreen(navController, viewModel()) }
        composable<Detail> {
            val args = it.toRoute<Detail>()
            DetailScreen(navController, args.letterId)
        }
        composable<Settings> { SettingsScreen(navController) }
    }
}

@Serializable
object Start

@Serializable
object Login

@Serializable
object Home

@Serializable
object Scan

@Serializable
object Analysis

@Serializable
data class Detail(val letterId: Int)

@Serializable
object Settings