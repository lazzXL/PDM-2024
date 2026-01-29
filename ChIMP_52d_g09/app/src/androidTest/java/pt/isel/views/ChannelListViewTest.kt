package pt.isel.views

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import org.junit.Rule
import org.junit.Test
import pt.isel.domain.Channel
import pt.isel.domain.Visibility
import pt.isel.home.views.CHANNEL_ITEM_TEST_TAG
import pt.isel.home.views.CHANNEL_LIST_VIEW_TEST_TAG
import pt.isel.home.views.CREATE_BUTTON_TEST_TAG
import pt.isel.home.views.ChannelListView
import pt.isel.home.views.JOIN_BUTTON_TEST_TAG

class ChannelListViewTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val testChannels = listOf(
        Channel(id = 1u, name = "Channel 1", description = "Description 1", adminId = 1u, visibility = Visibility.PUBLIC),
        Channel(id = 2u, name = "Channel 2", description = "Description 2", adminId = 2u, visibility = Visibility.PUBLIC)
    )


    @Test
    fun channelListView_displaysJoinButton() {
        composeTestRule.setContent {
            ChannelListView(
                joinPrivateChannel = {},
                channels = testChannels,
                changeScreen = {},
                createChannel = {}
            )
        }

        composeTestRule.onNodeWithTag(JOIN_BUTTON_TEST_TAG)
            .assertIsDisplayed()
    }

    @Test
    fun channelListView_displaysCreateButton() {
        composeTestRule.setContent {
            ChannelListView(
                joinPrivateChannel = {},
                channels = testChannels,
                changeScreen = {},
                createChannel = {}
            )
        }

        composeTestRule.onNodeWithTag(CREATE_BUTTON_TEST_TAG)
            .assertIsDisplayed()
    }

    @Test
    fun channelListView_hasCorrectTestTag() {
        composeTestRule.setContent {
            ChannelListView(
                joinPrivateChannel = {},
                channels = testChannels,
                changeScreen = {},
                createChannel = {}
            )
        }

        composeTestRule.onNodeWithTag(CHANNEL_LIST_VIEW_TEST_TAG)
            .assertIsDisplayed()
    }
}