package pt.isel.views

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import org.junit.Rule
import org.junit.Test
import pt.isel.home.settings.views.ABOUT_AUTHORS_TEST_TAG
import pt.isel.home.settings.views.CREATE_INVITATION_TEST_TAG
import pt.isel.home.settings.views.SETTINGS_VIEW_TEST_TAG
import pt.isel.home.settings.views.SettingsView

class SettingsViewTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun settingsView_displaysCreateInvitation() {
        composeTestRule.setContent {
            SettingsView(
                onAboutAuthorsIntent = {},
                onCreateAnInvitationIntent = {}
            )
        }

        composeTestRule.onNodeWithTag(CREATE_INVITATION_TEST_TAG)
            .assertIsDisplayed()
    }

    @Test
    fun settingsView_displaysAboutAuthors() {
        composeTestRule.setContent {
            SettingsView(
                onAboutAuthorsIntent = {},
                onCreateAnInvitationIntent = {}
            )
        }

        composeTestRule.onNodeWithTag(ABOUT_AUTHORS_TEST_TAG)
            .assertIsDisplayed()
    }

    @Test
    fun settingsView_hasCorrectTestTag() {
        composeTestRule.setContent {
            SettingsView(
                onAboutAuthorsIntent = {},
                onCreateAnInvitationIntent = {}
            )
        }

        composeTestRule.onNodeWithTag(SETTINGS_VIEW_TEST_TAG)
            .assertIsDisplayed()
    }
}