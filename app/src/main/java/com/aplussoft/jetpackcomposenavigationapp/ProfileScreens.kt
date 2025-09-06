package com.aplussoft.jetpackcomposenavigationapp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
internal fun ProfileScreen(
    modifier: Modifier = Modifier,
    navigateToAccount: (userId: String) -> Unit,
    navigateToAbout: () -> Unit,
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Profile Screen")
        Spacer(modifier = modifier.height(16.dp))
        Button(
            onClick = { navigateToAccount("userId") }
        ) {
            Text(text = " Navigate to Account")
        }
        Spacer(modifier = modifier.height(16.dp))
        Button(
            onClick = { navigateToAbout() }
        ) {
            Text(text = " Navigate to About")
        }

    }
}


@Composable
internal fun AccountScreen(
    modifier: Modifier = Modifier,
    onNavigateBack: () -> Unit,
    userId: String,
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Account Screen: userId: $userId")
        Spacer(modifier = modifier.height(16.dp))
        Button(
            onClick = onNavigateBack
        ) {
            Text(text = " Back to Profile")
        }
    }
}

@Composable
internal fun AboutScreen(
    modifier: Modifier = Modifier,
    onNavigateBack: () -> Unit,
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "About Screen")
        Spacer(modifier = modifier.height(16.dp))
        Button(
            onClick = onNavigateBack
        ) {
            Text(text = " Back to Profile")
        }
    }
}