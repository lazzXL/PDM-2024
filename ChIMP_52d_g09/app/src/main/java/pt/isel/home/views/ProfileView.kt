package pt.isel.home.views

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pt.isel.domain.Email
import pt.isel.domain.User
import pt.isel.home.HomeViewModel
import pt.isel.ui.theme.BenficaRed
import pt.isel.ui.theme.ChIMP_52d_g09Theme

const val PROFILE_VIEW_TEST_TAG = "ProfileView"
const val USER_NAME_TEST_TAG = "UserName"
const val USER_EMAIL_TEST_TAG = "UserEmail"
const val LOG_OUT_BUTTON_TEST_TAG = "LogOutButton"

@Composable
fun ProfileView(
    modifier: Modifier = Modifier,
    user: User,
    logOutIntent: () -> Unit = {}
) {
    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag(PROFILE_VIEW_TEST_TAG),
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Spacer(modifier = Modifier.height(24.dp))
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = user.name,
                fontSize = 24.sp,
                color = BenficaRed,
                modifier = Modifier
                    .padding(top = 8.dp)
                    .testTag(USER_NAME_TEST_TAG)
            )
            Text(
                text = user.email.email,
                fontSize = 16.sp,
                color = Color.Gray,
                modifier = Modifier.testTag(USER_EMAIL_TEST_TAG)
            )
            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider(thickness = 1.dp, color = Color.LightGray)
            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { logOutIntent() },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .testTag(LOG_OUT_BUTTON_TEST_TAG),
                colors = ButtonDefaults.buttonColors(BenficaRed)
            ) {
                Text("Log Out")
            }
        }
    }
}