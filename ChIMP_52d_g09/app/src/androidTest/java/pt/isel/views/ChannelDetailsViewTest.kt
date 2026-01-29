package pt.isel.views

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import org.junit.Rule
import org.junit.Test
import pt.isel.channel.views.ADD_PARTICIPANT_BUTTON_TEST_TAG
import pt.isel.channel.views.CHANNEL_DESCRIPTION_TEST_TAG
import pt.isel.channel.views.CHANNEL_DETAILS_VIEW_TEST_TAG
import pt.isel.channel.views.CHANNEL_NAME_TEST_TAG
import pt.isel.channel.views.ChannelDetailsView
import pt.isel.channel.views.PARTICIPANTS_COUNT_TEST_TAG
import pt.isel.domain.Channel
import pt.isel.domain.Email
import pt.isel.domain.Participant
import pt.isel.domain.Permission
import pt.isel.domain.User
import pt.isel.domain.Visibility

class ChannelDetailsViewTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val testChannel = Channel(
        id = 1u,
        name = "Test Channel",
        description = "This is a test channel",
        adminId = 1u,
        visibility = Visibility.PRIVATE
    )

    private val testParticipants = listOf(
        Participant(id = 1u, user = User(id = 1u, name = "John Doe", email = Email("john.doe@example.com")), channel = testChannel, permission = Permission.READ_WRITE)
    )

    @Test
    fun channelDetailsView_displaysChannelName() {
        composeTestRule.setContent {
            ChannelDetailsView(
                channel = testChannel,
                participants = testParticipants,
                adminInfo = true,
                onReturnToChannel = {},
                onGenerateInvitationIntent = {},
                onExitChannel = {}
            )
        }

        composeTestRule.onNodeWithTag(CHANNEL_NAME_TEST_TAG)
            .assertIsDisplayed()
            .assertTextEquals("Test Channel")
    }

    @Test
    fun channelDetailsView_displaysChannelDescription() {
        composeTestRule.setContent {
            ChannelDetailsView(
                channel = testChannel,
                participants = testParticipants,
                adminInfo = true,
                onReturnToChannel = {},
                onGenerateInvitationIntent = {},
                onExitChannel = {}
            )
        }

        composeTestRule.onNodeWithTag(CHANNEL_DESCRIPTION_TEST_TAG)
            .assertIsDisplayed()
            .assertTextEquals("This is a test channel")
    }

    @Test
    fun channelDetailsView_displaysParticipantsCount() {
        composeTestRule.setContent {
            ChannelDetailsView(
                channel = testChannel,
                participants = testParticipants,
                adminInfo = true,
                onReturnToChannel = {},
                onGenerateInvitationIntent = {},
                onExitChannel = {}
            )
        }

        composeTestRule.onNodeWithTag(PARTICIPANTS_COUNT_TEST_TAG)
            .assertIsDisplayed()
            .assertTextEquals("Participants (1)")
    }

    @Test
    fun channelDetailsView_displaysAddParticipantButton() {
        composeTestRule.setContent {
            ChannelDetailsView(
                channel = testChannel,
                participants = testParticipants,
                adminInfo = true,
                onReturnToChannel = {},
                onGenerateInvitationIntent = {},
                onExitChannel = {}
            )
        }

        composeTestRule.onNodeWithTag(ADD_PARTICIPANT_BUTTON_TEST_TAG)
            .assertIsDisplayed()
    }

    @Test
    fun channelDetailsView_hasCorrectTestTag() {
        composeTestRule.setContent {
            ChannelDetailsView(
                channel = testChannel,
                participants = testParticipants,
                adminInfo = true,
                onReturnToChannel = {},
                onGenerateInvitationIntent = {},
                onExitChannel = {}
            )
        }

        composeTestRule.onNodeWithTag(CHANNEL_DETAILS_VIEW_TEST_TAG)
            .assertIsDisplayed()
    }
}