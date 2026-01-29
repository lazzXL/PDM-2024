package pt.isel.home.settings.views

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pt.isel.R
import pt.isel.ui.theme.BenficaRed

const val SETTINGS_VIEW_TEST_TAG = "SettingsView"
const val CREATE_INVITATION_TEST_TAG = "CreateInvitation"
const val ABOUT_AUTHORS_TEST_TAG = "AboutAuthors"

@Composable
fun SettingsView(
    onAboutAuthorsIntent: () -> Unit,
    onCreateAnInvitationIntent: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .testTag(SETTINGS_VIEW_TEST_TAG)
    ) {
        ShowSettingsColumns(R.string.createAnInvitation, onCreateAnInvitationIntent, CREATE_INVITATION_TEST_TAG)
        ShowSettingsColumns(R.string.aboutAuthors, onAboutAuthorsIntent, ABOUT_AUTHORS_TEST_TAG)
    }
}

@Composable
fun ShowSettingsColumns(
    resource1: Int,
    onClick: () -> Unit,
    testTag: String
) {
    Row(
        modifier = Modifier
            .padding(10.dp)
            .clickable { onClick() }
            .testTag(testTag),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            verticalArrangement = Arrangement.SpaceEvenly,
            horizontalAlignment = Alignment.Start
        ) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = stringResource(resource1),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = BenficaRed
            )
        }
    }
    HorizontalDivider(thickness = 1.dp, color = Color.LightGray)
}