package com.aplussoft.jetpackcomposenavigationapp

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable

@Serializable
object Search
@Serializable
data class SearchDetails(val wordId: String)
fun NavGraphBuilder.searchDestination(
    onNavigateToSearchDetails: (String) -> Unit,
) {
    composable<Search> {
        SearchScreen(
            onNavigateToSearchDetails = onNavigateToSearchDetails
        )
    }
}

fun NavController.onNavigateToSearchDetails(wordId: String) {
    navigate(SearchDetails(wordId))
}

fun NavGraphBuilder.searchDetailsDestination(
    onNavigateBack: () -> Unit,
) {
    composable<SearchDetails> {
        val searchDetails = it.toRoute<SearchDetails>()
        SearchDetailsScreen(
            wordId = searchDetails.wordId,
            onNavigateBack = onNavigateBack
        )

    }

}
