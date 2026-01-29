package pt.isel

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import pt.isel.ui.theme.ChIMP_52d_g09Theme

@Composable
fun MainActivityContent(
    checkTokenValidity: suspend () -> Boolean,
    navigateToHome: () -> Unit,
    navigateToAuthentication: () -> Unit
) {
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        val isTokenValid = checkTokenValidity()
        if (isTokenValid) {
            navigateToHome()
        } else {
            navigateToAuthentication()
        }
        isLoading = false
    }


    ChIMP_52d_g09Theme {
        if (isLoading) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.fillMaxSize()
            ) {
                CircularProgressIndicator()
            }
        } else {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.fillMaxSize()
            ) {
                Text("Redirecting...")
            }
        }
    }
}