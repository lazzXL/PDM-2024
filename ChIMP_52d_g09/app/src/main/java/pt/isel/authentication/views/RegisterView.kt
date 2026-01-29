package pt.isel.authentication.views

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.ClickableText
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import pt.isel.R
import pt.isel.ui.theme.BenficaRed
import java.util.UUID

const val REGISTER_VIEW_TEST_TAG = "RegisterView"
const val NAME_TEXT_FIELD_TEST_TAG = "NameTextField"
const val EMAIL_TEXT_FIELD_TEST_TAG = "EmailTextField"
const val PASSWORD_TEXT_FIELD_TEST_TAG = "PasswordTextField"
const val INVITATION_TEXT_FIELD_TEST_TAG = "InvitationTextField"
const val REGISTER_BUTTON_TEST_TAG = "RegisterButton"
const val BACK_TO_LOGIN_TEXT_TEST_TAG = "BackToLoginText"

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun RegisterView(
    onRegisterIntent: (UUID, String, String, String) -> Unit,
    onBackToLoginIntent: () -> Unit,
    modifier: Modifier = Modifier
) {
    var name by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var invitation by rememberSaveable { mutableStateOf("") }
    Scaffold(
        modifier = Modifier.testTag(REGISTER_VIEW_TEST_TAG)
    ) { innerPadding ->
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            Text(
                text = stringResource(R.string.create_an_account),
                style = MaterialTheme.typography.titleLarge,
                color = BenficaRed
            )
            Spacer(modifier = Modifier.height(100.dp))
            TextField(
                value = name,
                onValueChange = { name = it },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                label = { Text(stringResource(R.string.register_name)) },
                modifier = Modifier.testTag(NAME_TEXT_FIELD_TEST_TAG)
            )
            TextField(
                value = email,
                onValueChange = { email = it },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                label = { Text(stringResource(R.string.register_email)) },
                modifier = Modifier.testTag(EMAIL_TEXT_FIELD_TEST_TAG)
            )
            TextField(
                value = password,
                onValueChange = { password = it },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                label = { Text(stringResource(R.string.register_password)) },
                modifier = Modifier.testTag(PASSWORD_TEXT_FIELD_TEST_TAG)
            )
            TextField(
                value = invitation,
                onValueChange = { invitation = it },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                label = { Text(stringResource(R.string.register_invitation)) },
                modifier = Modifier.testTag(INVITATION_TEXT_FIELD_TEST_TAG)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = {
                    onRegisterIntent(UUID.fromString(invitation), name, email, password)
                },
                modifier = Modifier
                    .fillMaxWidth(0.68f)
                    .padding(top = 16.dp)
                    .testTag(REGISTER_BUTTON_TEST_TAG),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(Color(0xFFE30613))
            ) {
                Text(text = stringResource(R.string.register), color = Color.White)
            }
            Spacer(modifier = Modifier.height(8.dp))

            ClickableText(
                text = AnnotatedString(stringResource(R.string.already_haveAccount)),
                style = MaterialTheme.typography.bodyMedium,
                onClick = {
                    onBackToLoginIntent()
                },
                modifier = Modifier.testTag(BACK_TO_LOGIN_TEXT_TEST_TAG)
            )
        }
    }
}