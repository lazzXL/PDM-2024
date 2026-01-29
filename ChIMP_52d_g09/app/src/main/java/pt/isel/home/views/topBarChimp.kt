package pt.isel.home.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pt.isel.R

const val TOP_BAR_CHIMP_TEST_TAG = "TopBarChimp"
const val BACK_BUTTON_TEST_TAG = "BackButton"
const val SETTINGS_BUTTON_TEST_TAG = "SettingsButton"
const val APP_NAME_TEST_TAG = "AppName"
const val CHIMP_IMAGE_TEST_TAG = "ChimpImage"

@Composable
fun TopBarChimp(
    onReturnIntent: (() -> Unit)? = null,
    onNavigateToSettingsIntent: (() -> Unit)? = null,
    onAboutNavigate: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp)
            .padding(8.dp)
            .testTag(TOP_BAR_CHIMP_TEST_TAG),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {

            if (onReturnIntent != null) {
                IconButton(
                    onClick = onReturnIntent,
                    modifier = Modifier.testTag(BACK_BUTTON_TEST_TAG)
                ) {
                    Icon(
                        Icons.AutoMirrored.Outlined.ArrowBack,
                        contentDescription = "Back to Channel Details"
                    )
                }
            } else {
                Spacer(modifier = Modifier.size(48.dp))
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.weight(1f)
            ) {
                Image(
                    painter = painterResource(R.drawable.chimp),
                    contentDescription = null,
                    modifier = Modifier
                        .size(40.dp)
                        .testTag(CHIMP_IMAGE_TEST_TAG)
                )
                Spacer(modifier = Modifier.size(8.dp))
                ClickableText(
                    text = AnnotatedString(stringResource(R.string.app_name)),
                    style = TextStyle(
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    ),
                    modifier = Modifier.testTag(APP_NAME_TEST_TAG)
                ) {
                    onAboutNavigate()
                }
            }

            if (onNavigateToSettingsIntent != null) {
                IconButton(
                    onClick = onNavigateToSettingsIntent,
                    modifier = Modifier.testTag(SETTINGS_BUTTON_TEST_TAG)
                ) {
                    Icon(
                        Icons.Filled.Settings,
                        contentDescription = "Settings Icon"
                    )
                }
            } else {
                Spacer(modifier = Modifier.size(48.dp))
            }
        }

        HorizontalDivider(
            modifier = Modifier.padding(top = 8.dp),
            thickness = 1.dp,
            color = Color.Gray
        )
    }
}