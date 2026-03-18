package com.arturojas32.repaso2.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.arturojas32.repaso2.animations.FullAnimationAsState
import com.arturojas32.repaso2.animations.MyAnimateContent
import com.arturojas32.repaso2.animations.MyAnimatedContentSize
import com.arturojas32.repaso2.animations.MyAnimatedVisibility
import com.arturojas32.repaso2.animations.MyCrossFade
import com.arturojas32.repaso2.animations.MyInfiniteTransition
import com.arturojas32.repaso2.data.SettingsModel
import com.arturojas32.repaso2.navigation.types.genericCreateNavType
import com.arturojas32.repaso2.ui.screens.DetailScreen
import com.arturojas32.repaso2.ui.screens.HomeScreen
import com.arturojas32.repaso2.ui.screens.LoginScreen
import com.arturojas32.repaso2.ui.screens.SettingsScreen
import kotlin.reflect.typeOf

@Composable
fun NavigationWrapper(modifier: Modifier) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = MyInfiniteTransition
    ) {

        composable<MyAnimatedContentSize> {

            MyAnimatedContentSize(
                modifier = modifier
            )
        }
        composable<MyInfiniteTransition> {

            MyInfiniteTransition(
                modifier = modifier
            )
        }
        composable<MyCrossFade> {

            MyCrossFade(
                modifier = modifier
            )
        }
        composable<MyAnimateContent> {

            MyAnimateContent(
                modifier = modifier
            )
        }
        composable<MyAnimatedVisibility> {

            MyAnimatedVisibility(
                modifier = modifier
            )
        }
        composable<FullAnimationAsState> {

            FullAnimationAsState(
                modifier = modifier
            )
        }
        composable<LoginScreen> {

            LoginScreen(
                modifier = modifier,
                navigateToHome = { navController.navigate(HomeScreen) })
        }
        composable<HomeScreen> {
            HomeScreen(
                modifier = modifier,
                navigateBack = { navController.popBackStack() },
                navigateToDetail = { idFromHome, testFromHome ->
                    navController.navigate(
                        Detail(
                            id = idFromHome,
                            test = testFromHome
                        )
                    )
                })
        }
        composable<Detail> { navBackStackEntry ->
            val detail: Detail = navBackStackEntry.toRoute<Detail>()
            DetailScreen(id = detail.id, navigateToSettings = {
                navController.navigate(
                    Settings(
                        settingsModel = it
                    )
                )
            })
        }
        composable<Settings>(typeMap = mapOf(typeOf<SettingsModel>() to genericCreateNavType<SettingsModel>())) { navBackStackEntry ->
            val settings: Settings = navBackStackEntry.toRoute<Settings>()

            SettingsScreen(
                modifier = modifier,
                settingsModel = settings.settingsModel, navigateToHome = {
                    navController.navigate(LoginScreen) {
                        popUpTo<LoginScreen> { inclusive = true }
                    }
                }
            )
        }
    }
}




















