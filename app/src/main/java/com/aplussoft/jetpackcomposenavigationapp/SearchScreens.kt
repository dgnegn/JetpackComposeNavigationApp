package com.aplussoft.jetpackcomposenavigationapp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
internal fun SearchScreen(
    modifier: Modifier = Modifier,
    onNavigateToSearchDetails: (String) -> Unit
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Search Screen")
        Spacer(modifier = modifier.height(16.dp))
        Button(
            onClick = { onNavigateToSearchDetails("wordId") }
        ) {

            Text(text = " Navigate to Search Details")
        }

    }
}

@Composable
internal fun SearchDetailsScreen(
    modifier: Modifier = Modifier,
    wordId: String,
    onNavigateBack: () -> Unit,
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Search Details Screen: wordId: $wordId")
        Spacer(modifier = modifier.height(16.dp))
        Button(
            onClick =  onNavigateBack
        ) {

            Text(text = " Back to Search")
        }

    }
}