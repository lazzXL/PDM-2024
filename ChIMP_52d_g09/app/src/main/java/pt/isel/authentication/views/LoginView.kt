package pt.isel

import android.content.res.Configuration
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.ClickableText
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Call
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import pt.isel.ui.theme.BenficaRed

const val LOGIN_VIEW_TEST_TAG = "LoginView"
const val USERNAME_TEXT_FIELD_TEST_TAG = "UsernameTextField"
const val PASSWORD_TEXT_FIELD_TEST_TAG = "PasswordTextField"
const val LOGIN_BUTTON_TEST_TAG = "LoginButton"
const val REGISTER_TEXT_TEST_TAG = "RegisterText"

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun LoginView(
    modifier: Modifier = Modifier,
    onRegisterIntent : () ->Unit,
    onLoginIntent : (String, String) ->Unit
){
    var usernameInput by rememberSaveable { mutableStateOf("") }
    var passwordInput by rememberSaveable { mutableStateOf("") }
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.app_name)) },
                actions = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Outlined.Call, contentDescription = "")
                    }
                }
            )
        },
        modifier = Modifier
            .fillMaxSize()
            .testTag(LOGIN_VIEW_TEST_TAG)
    )
    { innerPadding ->
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            TextField(
                value = usernameInput,
                onValueChange = { usernameInput = it },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                label = { Text(stringResource(R.string.login_username_textbox)) },
                modifier = Modifier.testTag(USERNAME_TEXT_FIELD_TEST_TAG)
            )
            Spacer(modifier = Modifier.height(8.dp))
            TextField(
                value = passwordInput,
                onValueChange = { passwordInput = it },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                label = { Text(stringResource(R.string.login_password_textbox)) },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.testTag(PASSWORD_TEXT_FIELD_TEST_TAG)
            )
            Button(
                onClick = {
                    onLoginIntent(usernameInput, passwordInput)
                },
                modifier = Modifier
                    .fillMaxWidth(0.68f)
                    .padding(top = 16.dp)
                    .testTag(LOGIN_BUTTON_TEST_TAG),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors( BenficaRed)
            ) {
                Text(text = stringResource(R.string.login_button), color = Color.White)
            }
            Spacer(modifier = Modifier.height(8.dp))

            ClickableText(
                text = AnnotatedString( stringResource(R.string.register )),
                style = MaterialTheme.typography.bodyMedium,
                onClick = {
                    onRegisterIntent()
                },
                modifier = Modifier.testTag(REGISTER_TEXT_TEST_TAG)
            )
        }
    }
}

@Composable
fun LoadingLoginView(modifier: Modifier = Modifier) {
    val infiniteTransition = rememberInfiniteTransition(label = "")
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ), label = ""
    )
    ScreenOrientationPlaceholder {
        Image(
            painter = painterResource(R.drawable.chimp),
            contentDescription = "",
            modifier = Modifier
                .size(200.dp)
                .rotate(rotation),
        )
    }
}

@Composable
fun ScreenOrientationPlaceholder(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    val orientation = LocalConfiguration.current.orientation
    when (orientation) {
        Configuration.ORIENTATION_PORTRAIT -> {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = modifier.fillMaxSize()
            ) {
                content()
            }
        }
        else -> {
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
                modifier = modifier.fillMaxSize()
            ) {
                content()
            }
        }
    }
}