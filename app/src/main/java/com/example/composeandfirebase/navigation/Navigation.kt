package com.example.composeandfirebase.navigation

import androidx.compose.animation.*
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.composeandfirebase.screen.AddEditFireStoreScreen
import com.example.composeandfirebase.screen.GetDeleteFireStoreScreen
import com.google.accompanist.navigation.animation.AnimatedNavHost
import com.google.accompanist.navigation.animation.composable
import com.google.accompanist.navigation.animation.rememberAnimatedNavController

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun Nav() {
    val navController = rememberAnimatedNavController()

    AnimatedNavHost(
        navController = navController,
        startDestination = "GetDeleteFireStoreScreen",
        builder = {
            composable(
                route = "GetDeleteFireStoreScreen",
                exitTransition = {
                    slideOutHorizontally(
                        targetOffsetX = { it / 6 },
                        animationSpec = tween(
                            700,
                            easing = FastOutLinearInEasing
                        )
                    ) + fadeOut(
                        animationSpec = tween(700),
                        targetAlpha = 0.5F,
                    )
                },
                popEnterTransition = {
                    slideInHorizontally(
                        initialOffsetX = { it / 6 },
                        animationSpec = tween(
                            500,
                            easing = FastOutLinearInEasing
                        )
                    ) + fadeIn(
                        animationSpec = tween(500),
                        initialAlpha = 0.5F,
                    )
                },
            ) {
                GetDeleteFireStoreScreen(navController)
            }
            composable(
                route = "AddEditFireStoreScreen?" +
                        "id={id}" +
                        "&name={name}" +
                        "&number={number}" +
                        "&address={address}",
                arguments = listOf(
                    navArgument("id") {
                        type = NavType.StringType
                        nullable = true
                        defaultValue = ""
                    },
                    navArgument("name") {
                        type = NavType.StringType
                        nullable = true
                        defaultValue = ""
                    },
                    navArgument("number") {
                        type = NavType.StringType
                        nullable = true
                        defaultValue = ""
                    },
                    navArgument("address") {
                        type = NavType.StringType
                        nullable = true
                        defaultValue = ""
                    },
                ),
                enterTransition = {
//                    when (targetState.destination.route) {
//                        "Red" ->
//                        else -> null
//                    }
                    slideInHorizontally(
                        initialOffsetX = { -it },
                        animationSpec = tween(
                            700,
                            easing = FastOutSlowInEasing
                        )
                    ) + fadeIn(animationSpec = tween(700))
                },
                popExitTransition = {
                    slideOutHorizontally(
                        targetOffsetX = { -it },
                        animationSpec = tween(
                            500,
                            easing = FastOutSlowInEasing
                        )
                    ) + fadeOut(animationSpec = tween(500))
                },
            ) {
                val id = it.arguments?.getString("id")
                val name = it.arguments?.getString("name")
                val number = it.arguments?.getString("number")
                val address = it.arguments?.getString("address")

                AddEditFireStoreScreen(
                    navController = navController,
                    id = id.toString(),
                    name = name.toString(),
                    number = number.toString(),
                    address = address.toString(),
                )
            }
        }
    )
}