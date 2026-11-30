package com.example.androidpractices.feature.profile.navigation

import androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import com.example.androidpractices.feature.profile.ui.ProfileEditRoute
import com.example.androidpractices.feature.profile.ui.ProfileRoute

/** Маршруты вкладки «Профиль». Приложению нужны только граф и его стартовый экран. */
object ProfileDestinations {
    const val GRAPH = "profile"
    const val START = "profile/view"
    internal const val EDIT = "profile/edit"
}

private const val ANIM_MS = 300

/** Вкладка «Профиль» со своим стеком: просмотр → редактирование. */
fun NavGraphBuilder.profileGraph(navController: NavHostController) {
    navigation(startDestination = ProfileDestinations.START, route = ProfileDestinations.GRAPH) {
        composable(ProfileDestinations.START) { entry ->
            ProfileRoute(
                onEdit = {
                    if (entry.isResumed()) navController.navigate(ProfileDestinations.EDIT)
                },
            )
        }
        composable(
            route = ProfileDestinations.EDIT,
            // Редактирование выезжает снизу, как модальный экран.
            enterTransition = {
                slideIntoContainer(SlideDirection.Up, tween(ANIM_MS)) + fadeIn(tween(ANIM_MS))
            },
            popExitTransition = {
                slideOutOfContainer(SlideDirection.Down, tween(ANIM_MS)) + fadeOut(tween(ANIM_MS))
            },
        ) { entry ->
            ProfileEditRoute(
                onClose = { if (entry.isResumed()) navController.popBackStack() },
            )
        }
    }
}

/** Защита от двойных нажатий: навигация только с экрана, который сейчас на переднем плане. */
private fun NavBackStackEntry.isResumed(): Boolean =
    lifecycle.currentState == Lifecycle.State.RESUMED
