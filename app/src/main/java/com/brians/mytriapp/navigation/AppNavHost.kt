package com.brians.mytriapp.navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.brians.mytriapp.data.AuthViewModel
import com.brians.mytriapp.data.PaymentViewModel
import com.brians.mytriapp.data.ProfileViewModel
import com.brians.mytriapp.data.ProjectViewModel
import com.brians.mytriapp.ui.theme.screens.CreateProjectScreen
import com.brians.mytriapp.ui.theme.screens.ExploreProjectsScreen
import com.brians.mytriapp.ui.theme.screens.HomeScreen
import com.brians.mytriapp.ui.theme.screens.LoginScreen
import com.brians.mytriapp.ui.theme.screens.PaymentScreen
import com.brians.mytriapp.ui.theme.screens.PaymentSuccessScreen
import com.brians.mytriapp.ui.theme.screens.ProfileScreen
import com.brians.mytriapp.ui.theme.screens.ProjectDetailsScreen
import com.brians.mytriapp.ui.theme.screens.ProjectHubScreen
import com.brians.mytriapp.ui.theme.screens.ProjectSuccessScreen
import com.brians.mytriapp.ui.theme.screens.RegistrationScreen
import com.brians.mytriapp.ui.theme.screens.SplashScreen


@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = SPLASH_SCREEN_URL
) {

    val profileViewModel: ProfileViewModel = viewModel()
    val paymentViewModel: PaymentViewModel = viewModel()
    val authViewModel: AuthViewModel = viewModel()
    val projectViewModel: ProjectViewModel = viewModel()

    NavHost(
        navController = navController,
        modifier = modifier,
        startDestination = startDestination,
        enterTransition = { slideInHorizontally(initialOffsetX = { 1000 }) + fadeIn() },
        exitTransition = { slideOutHorizontally(targetOffsetX = { -1000 }) + fadeOut() },
        popEnterTransition = { slideInHorizontally(initialOffsetX = { -1000 }) + fadeIn() },
        popExitTransition = { slideOutHorizontally(targetOffsetX = { 1000 }) + fadeOut() }
    ) {
        composable(SPLASH_SCREEN_URL){
            SplashScreen(navController)

        }
        // --- AUTH SCREENS ---
        composable(LOGIN_URL) {
            LoginScreen(navController,authViewModel)
        }

        composable(REGISTER_URL) {
            RegistrationScreen(navController,authViewModel)
        }

        // --- MAIN CONTENT SCREENS ---
        composable(HOME_SCREEN_URL) {
            HomeScreen(navController, projectViewModel)
        }

        composable(EXPLORE_SCREEN_URL) {
            ExploreProjectsScreen(navController, projectViewModel)
        }

        composable(PROFILE_SCREEN_URL) {
            ProfileScreen(navController,profileViewModel)
        }

        // --- PROJECT MANAGEMENT ---
        composable(PROJECT_HUB_SCREEN_URL) {
            ProjectHubScreen(navController, projectViewModel)
        }

        composable(PROJECT_CREATION_URL) {
            CreateProjectScreen(navController, projectViewModel)
        }

        // --- PAYMENT & DETAILS ---
        composable("${PAYMENT_SCREEN_URL}/{projectTitle}") { backStackEntry ->
            val title = backStackEntry.arguments?.getString("projectTitle") ?: ""
            PaymentScreen(navController, title,paymentViewModel)
        }

        composable(PROJECT_SUCCESS_SCREEN) {
            ProjectSuccessScreen(navController)
        }

        composable("${PROJECT_DETAILS_SCREEN_URL}/{projectTitle}") { backStackEntry ->
            val title = backStackEntry.arguments?.getString("projectTitle") ?: "Project"
            ProjectDetailsScreen(navController, title)
        }

        composable("${PROJECT_SUCCESS_SCREEN}/{projectTitle}") { backStackEntry ->
            val title = backStackEntry.arguments?.getString("projectTitle") ?: ""
            PaymentSuccessScreen(navController, title)
        }

    } // End of NavHost
} // End of AppNavHost
