package pt.isel.views

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import org.junit.Rule
import org.junit.Test
import pt.isel.channel.views.COPY_BUTTON_TEST_TAG
import pt.isel.channel.views.GENERATE_BUTTON_TEST_TAG
import pt.isel.channel.views.INVITE_CODE_TEXT_TEST_TAG
import pt.isel.channel.views.INVITE_CODE_VIEW_TEST_TAG
import pt.isel.channel.views.InviteCodeView
import pt.isel.channel.views.SHARE_BUTTON_TEST_TAG

class InviteCodeViewTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun inviteCodeView_displaysCodeWhenCodeIsNotEmpty() {
        val testCode = "123456"
        composeTestRule.setContent {
            InviteCodeView(
                inviteShareText = "Share this code: ",
                generateInvitation = {},
                prevCode = testCode
            )
        }

        composeTestRule.onNodeWithTag(INVITE_CODE_TEXT_TEST_TAG)
            .assertIsDisplayed()
            .assertTextEquals(testCode)
    }

    @Test
    fun inviteCodeView_displaysGenerateButton() {
        composeTestRule.setContent {
            InviteCodeView(
                inviteShareText = "Share this code: ",
                generateInvitation = {},
                prevCode = ""
            )
        }

        composeTestRule.onNodeWithTag(GENERATE_BUTTON_TEST_TAG)
            .assertIsDisplayed()
    }

    @Test
    fun inviteCodeView_displaysCopyButton() {
        composeTestRule.setContent {
            InviteCodeView(
                inviteShareText = "Share this code: ",
                generateInvitation = {},
                prevCode = ""
            )
        }

        composeTestRule.onNodeWithTag(COPY_BUTTON_TEST_TAG)
            .assertIsDisplayed()
    }

    @Test
    fun inviteCodeView_displaysShareButton() {
        composeTestRule.setContent {
            InviteCodeView(
                inviteShareText = "Share this code: ",
                generateInvitation = {},
                prevCode = ""
            )
        }

        composeTestRule.onNodeWithTag(SHARE_BUTTON_TEST_TAG)
            .assertIsDisplayed()
    }

    @Test
    fun inviteCodeView_hasCorrectTestTag() {
        composeTestRule.setContent {
            InviteCodeView(
                inviteShareText = "Share this code: ",
                generateInvitation = {},
                prevCode = ""
            )
        }

        composeTestRule.onNodeWithTag(INVITE_CODE_VIEW_TEST_TAG)
            .assertIsDisplayed()
    }
}