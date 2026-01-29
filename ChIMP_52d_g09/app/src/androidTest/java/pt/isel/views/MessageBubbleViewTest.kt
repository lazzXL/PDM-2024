package pt.isel.views

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertLeftPositionInRootIsEqualTo
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.unit.dp
import org.junit.Rule
import org.junit.Test
import pt.isel.channel.formatFriendlyTimestamp
import pt.isel.channel.views.MESSAGE_BUBBLE_TEST_TAG
import pt.isel.channel.views.MESSAGE_CONTENT_TEST_TAG
import pt.isel.channel.views.MESSAGE_SENDER_TEST_TAG
import pt.isel.channel.views.MESSAGE_TIMESTAMP_TEST_TAG
import pt.isel.channel.views.MessageBubble
import pt.isel.domain.*
import java.time.LocalDateTime

class MessageBubbleViewTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val testMessage = Message(1u, "Hello world!", LocalDateTime.now(), 123u)
    private val testParticipant = Participant(
        1u,
        User(1u, "John Pork", Email("johnpork@email.com")),
        Channel(1u, "Channel 1", "", 1u, Visibility.PRIVATE),
        Permission.READ_WRITE
    )

    @Test
    fun messageBubble_displaysMessageContent() {
        composeTestRule.setContent {
            MessageBubble(message = testMessage, participant = testParticipant, isUserMessage = false)
        }

        composeTestRule.onNodeWithTag(MESSAGE_CONTENT_TEST_TAG)
            .assertIsDisplayed()
            .assertTextEquals("Hello world!")
    }

    @Test
    fun messageBubble_displaysMessageSender() {
        composeTestRule.setContent {
            MessageBubble(message = testMessage, participant = testParticipant, isUserMessage = false)
        }

        composeTestRule.onNodeWithTag(MESSAGE_SENDER_TEST_TAG)
            .assertIsDisplayed()
            .assertTextEquals("John Pork")
    }

    @Test
    fun messageBubble_displaysMessageTimestamp() {
        val formattedTimestamp = formatFriendlyTimestamp(testMessage.date)

        composeTestRule.setContent {
            MessageBubble(message = testMessage, participant = testParticipant, isUserMessage = false)
        }

        composeTestRule.onNodeWithTag(MESSAGE_TIMESTAMP_TEST_TAG)
            .assertIsDisplayed()
            .assertTextEquals(formattedTimestamp)
    }
}