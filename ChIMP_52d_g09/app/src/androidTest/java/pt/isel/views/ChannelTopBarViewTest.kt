package pt.isel.views

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import org.junit.Rule
import org.junit.Test
import pt.isel.channel.views.CHANNEL_TOP_BAR_DETAILS_TEST_TAG
import pt.isel.channel.views.CHANNEL_TOP_BAR_RETURN_TEST_TAG
import pt.isel.channel.views.CHANNEL_TOP_BAR_TEST_TAG
import pt.isel.channel.views.CHANNEL_TOP_BAR_TITLE_TEST_TAG
import pt.isel.channel.views.ChannelTopBarView

class ChannelTopBarViewTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun channelTopBar_displaysChannelName() {
        val channelName = "Test Channel"
        composeTestRule.setContent {
            ChannelTopBarView(
                channelName = channelName,
                onReturnIntent = {},
                onGetChannelDetailsIntent = {}
            )
        }

        composeTestRule.onNodeWithTag(CHANNEL_TOP_BAR_TITLE_TEST_TAG)
            .assertIsDisplayed()
            .assertTextEquals(channelName)
    }

    @Test
    fun channelTopBar_displaysReturnButton() {
        composeTestRule.setContent {
            ChannelTopBarView(
                channelName = "Test Channel",
                onReturnIntent = {},
                onGetChannelDetailsIntent = {}
            )
        }

        composeTestRule.onNodeWithTag(CHANNEL_TOP_BAR_RETURN_TEST_TAG)
            .assertIsDisplayed()
    }

    @Test
    fun channelTopBar_displaysDetailsButton() {
        composeTestRule.setContent {
            ChannelTopBarView(
                channelName = "Test Channel",
                onReturnIntent = {},
                onGetChannelDetailsIntent = {}
            )
        }

        composeTestRule.onNodeWithTag(CHANNEL_TOP_BAR_DETAILS_TEST_TAG)
            .assertIsDisplayed()
    }

    @Test
    fun channelTopBar_hasCorrectTestTag() {
        composeTestRule.setContent {
            ChannelTopBarView(
                channelName = "Test Channel",
                onReturnIntent = {},
                onGetChannelDetailsIntent = {}
            )
        }

        composeTestRule.onNodeWithTag(CHANNEL_TOP_BAR_TEST_TAG)
            .assertIsDisplayed()
    }
}