package pt.isel.channel.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.Add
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
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pt.isel.channel.initChannel
import pt.isel.channel.initParticipants
import pt.isel.domain.Channel
import pt.isel.domain.Participant
import pt.isel.domain.Visibility
import pt.isel.ui.theme.BenficaRed

const val MAX_VISIBLE_PARTICIPANTS = 10
const val CHANNEL_DETAILS_VIEW_TEST_TAG = "channel_details_view"
const val CHANNEL_NAME_TEST_TAG = "channel_name"
const val CHANNEL_DESCRIPTION_TEST_TAG = "channel_description"
const val PARTICIPANTS_COUNT_TEST_TAG = "participants_count"
const val ADD_PARTICIPANT_BUTTON_TEST_TAG = "add_participant_button"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChannelDetailsView(
    channel: Channel,
    participants: List<Participant>,
    adminInfo: Boolean,
    onReturnToChannel: () -> Unit,
    onGenerateInvitationIntent: (UInt) -> Unit,
    onExitChannel: () -> Unit,
    modifier: Modifier = Modifier
) {

    var showAllParticipants by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .testTag(CHANNEL_DETAILS_VIEW_TEST_TAG),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        TopAppBar(
            title = {},
            navigationIcon = {
                IconButton(onClick = onReturnToChannel) {
                    Icon(
                        Icons.AutoMirrored.Outlined.ArrowBack,
                        contentDescription = "Back to Channel"
                    )
                }
            },
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = channel.name,
            style = MaterialTheme.typography.headlineMedium,
            color = BenficaRed,
            modifier = Modifier.testTag(CHANNEL_NAME_TEST_TAG)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = channel.description,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.testTag(CHANNEL_DESCRIPTION_TEST_TAG)
        )

        Spacer(modifier = Modifier.height(16.dp))
        if (channel.visibility == Visibility.PRIVATE) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text("Private")
                Icon(
                    Icons.Filled.Lock,
                    contentDescription = "Private"
                )
            }
        } else {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text("Public")
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                    Icons.Filled.Share,
                    contentDescription = "Public"
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Participants (${participants.size})",
                style = MaterialTheme.typography.headlineSmall,
                color = Color.Black,
                modifier = Modifier.testTag(PARTICIPANTS_COUNT_TEST_TAG)
            )
            if (adminInfo) {
                Button(
                    onClick = { onGenerateInvitationIntent(channel.id)},
                    colors = ButtonDefaults.buttonColors(Color(56, 102, 100)),
                    shape = CircleShape,
                    modifier = Modifier.testTag(ADD_PARTICIPANT_BUTTON_TEST_TAG)
                ) {
                    Icon(
                        Icons.Outlined.Add,
                        contentDescription = "Add participant",
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        val displayedParticipants =
            if (showAllParticipants) participants else participants.take(MAX_VISIBLE_PARTICIPANTS)

        LazyColumn(
            modifier = Modifier
                .width(300.dp)
                .padding(vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            items(displayedParticipants) { participant ->
                ParticipantItem(participant, isAdmin = participant.user.id == channel.adminId)
            }
        }

        if (participants.size > MAX_VISIBLE_PARTICIPANTS) {
            Button(
                onClick = { showAllParticipants = !showAllParticipants },
                colors = ButtonDefaults.buttonColors(Color(56, 102, 100)),
                modifier = Modifier.padding(top = 8.dp)
            ) {
                Text(text = if (showAllParticipants) "Show Less" else "See More")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onExitChannel,
            colors = ButtonDefaults.buttonColors(Color.Red),
            modifier = Modifier.padding(top = 8.dp)
        ) {
            Text(text = "Exit Channel")
        }
    }
}
@Preview(showBackground = true)
@Composable
private fun ChannelDetailsPreview() {
    ChannelDetailsView(initChannel, initParticipants, true, {}, {}, {})
}