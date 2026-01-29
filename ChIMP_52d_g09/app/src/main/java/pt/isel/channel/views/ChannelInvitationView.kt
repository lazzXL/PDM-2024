package pt.isel.channel.views

import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pt.isel.R
import java.util.UUID

const val INVITE_CODE_VIEW_TEST_TAG = "invite_code_view"
const val INVITE_CODE_TEXT_TEST_TAG = "invite_code_text"
const val GENERATE_BUTTON_TEST_TAG = "generate_button"
const val COPY_BUTTON_TEST_TAG = "copy_button"
const val SHARE_BUTTON_TEST_TAG = "share_button"

@Composable
fun InviteCodeView(
    inviteShareText: String,
    generateInvitation: () -> Unit,
    prevCode: String?,
    modifier: Modifier = Modifier
) {
    val clipboardManager = LocalClipboardManager.current
    val context = LocalContext.current
    val code = prevCode ?: ""
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .testTag(INVITE_CODE_VIEW_TEST_TAG),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = stringResource(R.string.generateInvitationTopText),
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .height(60.dp)
                .border(width = 1.dp, color = Color.Gray, shape = MaterialTheme.shapes.medium)
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (code.isEmpty()) {
                Text(
                    text = stringResource(R.string.generateInvitationBoxPlaceholder) ,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 1,
                    color = Color.Gray
                )
            } else {
                Text(
                    text = code,
                    style = MaterialTheme.typography.headlineSmall,
                    maxLines = 1,
                    color = Color.DarkGray,
                    modifier = Modifier.testTag(INVITE_CODE_TEXT_TEST_TAG)
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {

            IconButton(
                onClick = { clipboardManager.setText(AnnotatedString(code)) },
                modifier = Modifier.testTag(COPY_BUTTON_TEST_TAG)
            ) {
                Image(
                    painter = painterResource(R.drawable.copy),
                    contentDescription = "",
                    modifier = Modifier.size(30.dp),
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            IconButton(
                onClick = {
                    val sendIntent = Intent().apply {
                        action = Intent.ACTION_SEND
                        putExtra(Intent.EXTRA_TEXT, inviteShareText + code)
                        type = "text/plain"
                    }
                    context.startActivity(Intent.createChooser(sendIntent, "Share Invitation Code"))
                },
                modifier = Modifier.testTag(SHARE_BUTTON_TEST_TAG)
            ) {
                Icon(
                    Icons.Outlined.Share,
                    contentDescription = "Share Code",
                )
            }

            Spacer(modifier = Modifier.width(16.dp))


        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { generateInvitation() },
            colors = ButtonDefaults.buttonColors(Color(56, 102, 100)),
            modifier = Modifier.testTag(GENERATE_BUTTON_TEST_TAG)
        ) {
            Text( stringResource(R.string.generateInvitationCodeButtonText))
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChannelInviteCodeView(
    prevCode: String?,
    onReturnToChannelDetails: () -> Unit,
    generateInvitation: () -> Unit,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = {},
        navigationIcon = {
            IconButton(onClick = onReturnToChannelDetails) {
                Icon(
                    Icons.AutoMirrored.Outlined.ArrowBack,
                    contentDescription = "Back to Channel Details"
                )
            }
        }
    )
    InviteCodeView(
        stringResource(R.string.generateChannelInvitationShareText),
        {generateInvitation()},
        prevCode
    )
}

@Preview(showBackground = true)
@Composable
private fun ChannelInvitationPreview() {
    InviteCodeView("", {}, "")
}