package pt.isel.views

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import org.junit.Rule
import org.junit.Test
import pt.isel.channel.views.PARTICIPANT_ADMIN_TEST_TAG
import pt.isel.channel.views.PARTICIPANT_NAME_TEST_TAG
import pt.isel.channel.views.PARTICIPANT_PERMISSION_TEST_TAG
import pt.isel.channel.views.ParticipantItem
import pt.isel.domain.Channel
import pt.isel.domain.Participant
import pt.isel.domain.Permission
import pt.isel.domain.User
import pt.isel.domain.Email
import pt.isel.domain.Visibility

class ChannelParticipantItemViewTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val testChannel = Channel(
        id = 1u,
        name = "Channel 1",
        description = "Description",
        adminId = 1u,
        visibility = Visibility.PUBLIC
    )

    private val testParticipant = Participant(
        id = 1u,
        user = User(id = 1u, name = "John Doe", email = Email("john.doe@example.com")),
        channel = testChannel,
        permission = Permission.READ_WRITE
    )

    @Test
    fun participantItem_displaysParticipantName() {
        composeTestRule.setContent {
            ParticipantItem(participant = testParticipant, isAdmin = false)
        }

        composeTestRule.onNodeWithTag(PARTICIPANT_NAME_TEST_TAG)
            .assertIsDisplayed()
            .assertTextEquals("John Doe")
    }

    @Test
    fun participantItem_displaysAdminBadge() {
        composeTestRule.setContent {
            ParticipantItem(participant = testParticipant, isAdmin = true)
        }

        composeTestRule.onNodeWithTag(PARTICIPANT_ADMIN_TEST_TAG)
            .assertIsDisplayed()
            .assertTextEquals("Admin")
    }

    @Test
    fun participantItem_displaysReadWritePermissionIcon() {
        composeTestRule.setContent {
            ParticipantItem(participant = testParticipant, isAdmin = false)
        }

        composeTestRule.onNodeWithTag(PARTICIPANT_PERMISSION_TEST_TAG)
            .assertIsDisplayed()
    }

}