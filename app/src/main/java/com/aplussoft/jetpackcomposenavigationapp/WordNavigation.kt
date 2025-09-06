package com.aplussoft.jetpackcomposenavigationapp

import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable

@Serializable
object Words

fun NavGraphBuilder.wordsDestination(
    onNavigateToWordDetails: (String) -> Unit,
    paddingValues: Modifier
) {
    composable<Words>{
        WordsScreens(
            onNavigateToWordDetails = onNavigateToWordDetails
        )

    }

}

fun NavController.onNavigateToWordDetails(word: String){
    navigate(WordDetails(word))
}

@Serializable
internal data class WordDetails(val word: String)

fun NavGraphBuilder.wordDetailsDestination(
    onNavigateBack: () -> Unit,
){
    composable<WordDetails>{
        val wordDetails = it.toRoute<WordDetails>()
        WordDetailsScreen(
            word = wordDetails.word,
            onNavigateBack = onNavigateBack
        )
    }

}