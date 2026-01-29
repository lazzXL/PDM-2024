package pt.isel.channel.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pt.isel.R
import pt.isel.channel.formatFriendlyTimestamp
import pt.isel.domain.Channel
import pt.isel.domain.Email
import pt.isel.domain.Message
import pt.isel.domain.Participant
import pt.isel.domain.Permission
import pt.isel.domain.User
import pt.isel.domain.Visibility
import pt.isel.ui.theme.DarkGreen
import pt.isel.ui.theme.LightBlue
import java.time.LocalDateTime

const val MAX_MESSAGE_BUBBLE_WIDTH = 0.7f
const val MESSAGE_BUBBLE_TEST_TAG = "message_bubble"
const val MESSAGE_CONTENT_TEST_TAG = "message_content"
const val MESSAGE_TIMESTAMP_TEST_TAG = "message_timestamp"
const val MESSAGE_SENDER_TEST_TAG = "message_sender"


@Composable
fun MessageBubble(message: Message, participant: Participant, isUserMessage: Boolean) {
    val alignment = if (isUserMessage) Arrangement.End else Arrangement.Start
    val bubbleColor: Color = if (isUserMessage) LightBlue else DarkGreen

    val configuration = LocalConfiguration.current
    val screenWidth = configuration.screenWidthDp.dp

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 4.dp),
        horizontalArrangement = alignment
    ) {
        Box(
            modifier = Modifier
                .background(
                    color = bubbleColor,
                    shape = RoundedCornerShape(8.dp)
                )
                .padding(8.dp)
                .widthIn(max = screenWidth * MAX_MESSAGE_BUBBLE_WIDTH)
                .testTag(MESSAGE_BUBBLE_TEST_TAG)
        ) {
            Column {
                Text(
                    text = if (isUserMessage) stringResource(R.string.message_own_name) else participant.user.name,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White,
                    modifier = Modifier.padding(bottom = 2.dp).testTag(MESSAGE_SENDER_TEST_TAG)
                )
                Text(
                    text = message.content,
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White,
                    modifier = Modifier.testTag(MESSAGE_CONTENT_TEST_TAG)
                )
                Text(
                    text = formatFriendlyTimestamp(message.date),
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.Black,
                    modifier = Modifier
                        .padding(top = 4.dp)
                        .testTag(MESSAGE_TIMESTAMP_TEST_TAG)
                )
            }
        }
    }
}

@Preview
@Composable
fun MessageBubbleOwnPreview(){
    MessageBubble(
        Message(1u, "Hello world!", LocalDateTime.now(), 123u),
        Participant(1u, User(1u,"John Pork", Email("johnpork@email.com")),  Channel(1u, "Channel 1", "", 1u, Visibility.PRIVATE), Permission.READ_WRITE),
        true
    )
}

@Preview
@Composable
fun MessageBubbleOtherPreview(){
    MessageBubble(
        Message(1u, "Hello world!", LocalDateTime.now(), 123u),
        Participant(1u, User(1u,"John Pork", Email("johnpork@email.com")),  Channel(1u, "Channel 1", "", 1u, Visibility.PRIVATE), Permission.READ_WRITE),
        false
    )
}

