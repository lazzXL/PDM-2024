package pt.isel.channel.views

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import pt.isel.R

private const val TITLE_SIZE = 20

const val CHANNEL_TOP_BAR_TEST_TAG = "channel_top_bar"
const val CHANNEL_TOP_BAR_TITLE_TEST_TAG = "channel_top_bar_title"
const val CHANNEL_TOP_BAR_RETURN_TEST_TAG = "channel_top_bar_return"
const val CHANNEL_TOP_BAR_DETAILS_TEST_TAG = "channel_top_bar_details"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChannelTopBarView(
    channelName: String,
    onReturnIntent: () -> Unit,
    onGetChannelDetailsIntent: () -> Unit
) {
    TopAppBar(
        title = {
            Text(
                text = channelName,
                fontSize = TITLE_SIZE.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag(CHANNEL_TOP_BAR_TITLE_TEST_TAG)
            )
        },
        navigationIcon = {
            IconButton(
                onClick = onReturnIntent,
                modifier = Modifier.testTag(CHANNEL_TOP_BAR_RETURN_TEST_TAG)
            ) {
                Icon(
                    Icons.AutoMirrored.Outlined.ArrowBack,
                    contentDescription = stringResource(R.string.back_button_content_description),
                )
            }
        },
        actions = {
            IconButton(
                onClick = onGetChannelDetailsIntent,
                modifier = Modifier.testTag(CHANNEL_TOP_BAR_DETAILS_TEST_TAG)
            ) {
                Icon(
                    Icons.Outlined.Info,
                    contentDescription = stringResource(R.string.channel_details_action_content_description),
                )
            }
        },
        modifier = Modifier.testTag(CHANNEL_TOP_BAR_TEST_TAG)
    )
}

@Preview
@Composable
fun ChannelTopBarPreview(){
    ChannelTopBarView(
        "Channel",
        {},
        {},
    )
}