package pt.isel.channel.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pt.isel.R
import pt.isel.ui.theme.DarkGreen
import pt.isel.ui.theme.LightBlue
import pt.isel.ui.theme.LightGray

private const val MAX_TEXT_BOX_HEIGHT_RATIO = 0.25
private const val TEXT_BOX_OUTSIDE_PADDING = 8
private const val TEXT_BOX_SHADOW_PADDING = 8
private const val SEND_BUTTON_PADDING = 8
private const val SEND_BUTTON_SIZE = 80

const val CHANNEL_MESSAGE_WRITE_SEND_BOX_TEST_TAG = "channel_message_write_send_box"
const val CHANNEL_MESSAGE_TEXT_FIELD_TEST_TAG = "channel_message_text_field"
const val CHANNEL_MESSAGE_SEND_BUTTON_TEST_TAG = "channel_message_send_button"


@Composable
fun ChannelTextBoxView(
    currentInput: String,
    onSendMessage: () -> Unit,
    onMessageChange: (String) -> Unit,
    sendMessageButtonEnabled: Boolean,
    modifier: Modifier = Modifier
) {
    val configuration = LocalConfiguration.current
    val screenHeight = configuration.screenHeightDp
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .fillMaxWidth()
            .background(LightGray)
            .testTag(CHANNEL_MESSAGE_WRITE_SEND_BOX_TEST_TAG)
    ) {
        TextField(
            value = currentInput,
            onValueChange = onMessageChange,
            placeholder = { Text(stringResource(R.string.channel_message_input_placeholder)) },
            modifier = Modifier
                .weight(1f)
                .padding(TEXT_BOX_OUTSIDE_PADDING.dp)
                .background(Color.LightGray, MaterialTheme.shapes.small)
                .padding(TEXT_BOX_SHADOW_PADDING.dp)
                .heightIn(max = (screenHeight * MAX_TEXT_BOX_HEIGHT_RATIO).dp)
                .testTag(CHANNEL_MESSAGE_TEXT_FIELD_TEST_TAG)
        )

        Button(
            onClick = { onSendMessage() },
            enabled = sendMessageButtonEnabled && currentInput.isNotBlank(),
            colors = ButtonColors(LightBlue, DarkGreen, LightGray,DarkGreen),
            modifier = Modifier
                .padding(end = SEND_BUTTON_PADDING.dp)
                .size(SEND_BUTTON_SIZE.dp)
                .testTag(CHANNEL_MESSAGE_SEND_BUTTON_TEST_TAG),
            shape = CircleShape,
        ) {
            Text(
                stringResource(R.string.channel_send_message_button_text),
                maxLines = 1
            )
        }
    }
}

