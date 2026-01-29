package pt.isel.views

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import org.junit.Rule
import org.junit.Test
import pt.isel.channel.views.CHANNEL_MESSAGE_SEND_BUTTON_TEST_TAG
import pt.isel.channel.views.CHANNEL_MESSAGE_TEXT_FIELD_TEST_TAG
import pt.isel.channel.views.CHANNEL_MESSAGE_WRITE_SEND_BOX_TEST_TAG
import pt.isel.channel.views.ChannelTextBoxView

class ChannelTextBoxViewTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun channelTextBox_displaysTextField() {
        composeTestRule.setContent {
            ChannelTextBoxView(
                currentInput = "Test message",
                onSendMessage = {},
                onMessageChange = {},
                sendMessageButtonEnabled = true
            )
        }

        composeTestRule.onNodeWithTag(CHANNEL_MESSAGE_TEXT_FIELD_TEST_TAG)
            .assertIsDisplayed()
            .assertTextEquals("Test message")
    }

    @Test
    fun channelTextBox_displaysSendButton() {
        composeTestRule.setContent {
            ChannelTextBoxView(
                currentInput = "",
                onSendMessage = {},
                onMessageChange = {},
                sendMessageButtonEnabled = true
            )
        }

        composeTestRule.onNodeWithTag(CHANNEL_MESSAGE_SEND_BUTTON_TEST_TAG)
            .assertIsDisplayed()
    }

    @Test
    fun channelTextBox_sendButtonIsDisabledWhenInputIsEmpty() {
        composeTestRule.setContent {
            ChannelTextBoxView(
                currentInput = "",
                onSendMessage = {},
                onMessageChange = {},
                sendMessageButtonEnabled = true
            )
        }

        composeTestRule.onNodeWithTag(CHANNEL_MESSAGE_SEND_BUTTON_TEST_TAG)
            .assertIsDisplayed()
            .assertIsNotEnabled()
    }

    @Test
    fun channelTextBox_sendButtonIsEnabledWhenInputIsNotEmpty() {
        composeTestRule.setContent {
            ChannelTextBoxView(
                currentInput = "Test message",
                onSendMessage = {},
                onMessageChange = {},
                sendMessageButtonEnabled = true
            )
        }

        composeTestRule.onNodeWithTag(CHANNEL_MESSAGE_SEND_BUTTON_TEST_TAG)
            .assertIsDisplayed()
            .assertIsEnabled()
    }

    @Test
    fun channelTextBox_hasCorrectTestTag() {
        composeTestRule.setContent {
            ChannelTextBoxView(
                currentInput = "",
                onSendMessage = {},
                onMessageChange = {},
                sendMessageButtonEnabled = true
            )
        }

        composeTestRule.onNodeWithTag(CHANNEL_MESSAGE_WRITE_SEND_BOX_TEST_TAG)
            .assertIsDisplayed()
    }
}