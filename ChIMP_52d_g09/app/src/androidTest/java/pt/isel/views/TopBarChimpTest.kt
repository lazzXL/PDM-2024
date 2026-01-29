package pt.isel.views

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import org.junit.Rule
import org.junit.Test
import pt.isel.home.views.APP_NAME_TEST_TAG
import pt.isel.home.views.BACK_BUTTON_TEST_TAG
import pt.isel.home.views.CHIMP_IMAGE_TEST_TAG
import pt.isel.home.views.SETTINGS_BUTTON_TEST_TAG
import pt.isel.home.views.TOP_BAR_CHIMP_TEST_TAG
import pt.isel.home.views.TopBarChimp


class TopBarChimpTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun topBarChimp_displaysBackButton() {
        composeTestRule.setContent {
            TopBarChimp(
                onReturnIntent = {}
            )
        }

        composeTestRule.onNodeWithTag(BACK_BUTTON_TEST_TAG)
            .assertIsDisplayed()
    }

    @Test
    fun topBarChimp_displaysSettingsButton() {
        composeTestRule.setContent {
            TopBarChimp(
                onNavigateToSettingsIntent = {}
            )
        }

        composeTestRule.onNodeWithTag(SETTINGS_BUTTON_TEST_TAG)
            .assertIsDisplayed()
    }

    @Test
    fun topBarChimp_displaysAppName() {
        composeTestRule.setContent {
            TopBarChimp()
        }

        composeTestRule.onNodeWithTag(APP_NAME_TEST_TAG)
            .assertIsDisplayed()
    }

    @Test
    fun topBarChimp_displaysChimpImage() {
        composeTestRule.setContent {
            TopBarChimp()
        }

        composeTestRule.onNodeWithTag(CHIMP_IMAGE_TEST_TAG)
            .assertIsDisplayed()
    }

    @Test
    fun topBarChimp_hasCorrectTestTag() {
        composeTestRule.setContent {
            TopBarChimp()
        }

        composeTestRule.onNodeWithTag(TOP_BAR_CHIMP_TEST_TAG)
            .assertIsDisplayed()
    }
}