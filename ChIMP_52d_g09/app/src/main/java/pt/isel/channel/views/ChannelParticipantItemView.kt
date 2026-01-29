package pt.isel.channel.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Create
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pt.isel.R
import pt.isel.channel.initParticipants
import pt.isel.domain.Participant
import pt.isel.domain.Permission

const val PARTICIPANT_NAME_TEST_TAG = "participant_name"
const val PARTICIPANT_ADMIN_TEST_TAG = "participant_admin"
const val PARTICIPANT_PERMISSION_TEST_TAG = "participant_permission"
const val PARTICIPANT_ITEM_TEST_TAG = "participant_item"

@Composable
fun ParticipantItem(participant: Participant, isAdmin: Boolean) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(230, 230, 230), RoundedCornerShape(8.dp))
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = participant.user.name,
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Black,
            modifier = Modifier.weight(1f).testTag(PARTICIPANT_NAME_TEST_TAG)
        )

        if (isAdmin) {
            Text(
                text = "Admin",
                color = Color(255, 215, 0),
                style = MaterialTheme.typography.labelSmall,
                modifier = Modifier
                    .padding(start = 8.dp)
                    .background(Color(255, 165, 0), RoundedCornerShape(4.dp))
                    .padding(horizontal = 4.dp, vertical = 2.dp)
                    .testTag(PARTICIPANT_ADMIN_TEST_TAG)
            )

        }

        Spacer(modifier = Modifier.width(8.dp))


        if (participant.permission == Permission.READ_WRITE) {
            Icon(
                Icons.Outlined.Create,
                contentDescription = "Read-Write permission",
                modifier = Modifier.testTag(PARTICIPANT_PERMISSION_TEST_TAG)
            )
        } else {
            Image(
                painter = painterResource(R.drawable.eye_simple),
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ParticipantPreview() {
    ParticipantItem(initParticipants.first(), true)
}