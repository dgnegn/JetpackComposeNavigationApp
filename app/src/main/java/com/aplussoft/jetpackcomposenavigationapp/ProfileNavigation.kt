package com.aplussoft.jetpackcomposenavigationapp

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable

@Serializable
object Profile
@Serializable
data class Account(val userId: String)

@Serializable
object About

fun NavGraphBuilder.profileDestination(
    navigateToAccount: (userId: String) -> Unit,
    navigateToAbout: () -> Unit
){
    composable<Profile> {
        ProfileScreen(
            navigateToAccount =  navigateToAccount,
            navigateToAbout = navigateToAbout
        )
    }
}

fun NavController.onNavigateToAccount(userId: String){
    navigate(Account(userId))
}

fun NavController.onNavigateToAbout(){
    navigate(About)
}
fun NavGraphBuilder.accountDestination(
    onNavigateBack: () -> Unit,
){
    composable<Account> {
        val userId = it.toRoute<Account>()
        AccountScreen(
            onNavigateBack = onNavigateBack,
            userId = userId.userId

        )
    }
}

fun NavGraphBuilder.aboutDestination(
    onNavigateBack: () -> Unit
){
    composable<About> {
        AboutScreen(
            onNavigateBack = onNavigateBack
        )
    }
}

