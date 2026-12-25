package com.pc.instagramuiclone.ui.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.pc.instagramuiclone.data.sample.SampleData
import com.pc.instagramuiclone.ui.components.BottomNavTab
import com.pc.instagramuiclone.ui.components.InstagramBottomBar
import com.pc.instagramuiclone.ui.screens.HomeScreen
import com.pc.instagramuiclone.ui.screens.ProfileScreen
import com.pc.instagramuiclone.ui.theme.IgBackground

object InstagramRoute {
    const val HOME = "home"
    const val PROFILE = "profile"
}

@Composable
fun InstagramNavGraph(
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: InstagramRoute.HOME

    val selectedTab = when (currentRoute) {
        InstagramRoute.PROFILE -> BottomNavTab.PROFILE
        else -> BottomNavTab.HOME
    }

    fun navigateToTab(route: String) {
        if (currentRoute == route) return
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .background(IgBackground),
        containerColor = IgBackground,
        contentWindowInsets = WindowInsets.statusBars,
        bottomBar = {
            InstagramBottomBar(
                selectedTab = selectedTab,
                profileAvatarRes = SampleData.currentUser.avatarRes,
                onHomeClick = { navigateToTab(InstagramRoute.HOME) },
                onProfileClick = { navigateToTab(InstagramRoute.PROFILE) }
            )
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = InstagramRoute.HOME,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            enterTransition = { fadeIn(animationSpec = tween(120)) },
            exitTransition = { fadeOut(animationSpec = tween(120)) },
            popEnterTransition = { fadeIn(animationSpec = tween(120)) },
            popExitTransition = { fadeOut(animationSpec = tween(120)) }
        ) {
            composable(InstagramRoute.HOME) {
                HomeScreen()
            }
            composable(InstagramRoute.PROFILE) {
                ProfileScreen()
            }
        }
    }
}
