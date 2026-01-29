package pt.isel.views

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import org.junit.Rule
import org.junit.Test
import pt.isel.authentication.views.BACK_TO_LOGIN_TEXT_TEST_TAG
import pt.isel.authentication.views.EMAIL_TEXT_FIELD_TEST_TAG
import pt.isel.authentication.views.INVITATION_TEXT_FIELD_TEST_TAG
import pt.isel.authentication.views.NAME_TEXT_FIELD_TEST_TAG
import pt.isel.authentication.views.PASSWORD_TEXT_FIELD_TEST_TAG
import pt.isel.authentication.views.REGISTER_BUTTON_TEST_TAG
import pt.isel.authentication.views.REGISTER_VIEW_TEST_TAG
import pt.isel.authentication.views.RegisterView

class RegisterViewTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun registerView_displaysNameTextField() {
        composeTestRule.setContent {
            RegisterView(
                onRegisterIntent = { _, _, _, _ -> },
                onBackToLoginIntent = {}
            )
        }

        composeTestRule.onNodeWithTag(NAME_TEXT_FIELD_TEST_TAG)
            .assertIsDisplayed()
    }

    @Test
    fun registerView_displaysEmailTextField() {
        composeTestRule.setContent {
            RegisterView(
                onRegisterIntent = { _, _, _, _ -> },
                onBackToLoginIntent = {}
            )
        }

        composeTestRule.onNodeWithTag(EMAIL_TEXT_FIELD_TEST_TAG)
            .assertIsDisplayed()
    }

    @Test
    fun registerView_displaysPasswordTextField() {
        composeTestRule.setContent {
            RegisterView(
                onRegisterIntent = { _, _, _, _ -> },
                onBackToLoginIntent = {}
            )
        }

        composeTestRule.onNodeWithTag(PASSWORD_TEXT_FIELD_TEST_TAG)
            .assertIsDisplayed()
    }

    @Test
    fun registerView_displaysInvitationTextField() {
        composeTestRule.setContent {
            RegisterView(
                onRegisterIntent = { _, _, _, _ -> },
                onBackToLoginIntent = {}
            )
        }

        composeTestRule.onNodeWithTag(INVITATION_TEXT_FIELD_TEST_TAG)
            .assertIsDisplayed()
    }

    @Test
    fun registerView_displaysRegisterButton() {
        composeTestRule.setContent {
            RegisterView(
                onRegisterIntent = { _, _, _, _ -> },
                onBackToLoginIntent = {}
            )
        }

        composeTestRule.onNodeWithTag(REGISTER_BUTTON_TEST_TAG)
            .assertIsDisplayed()
    }

    @Test
    fun registerView_displaysBackToLoginText() {
        composeTestRule.setContent {
            RegisterView(
                onRegisterIntent = { _, _, _, _ -> },
                onBackToLoginIntent = {}
            )
        }

        composeTestRule.onNodeWithTag(BACK_TO_LOGIN_TEXT_TEST_TAG)
            .assertIsDisplayed()
    }

    @Test
    fun registerView_hasCorrectTestTag() {
        composeTestRule.setContent {
            RegisterView(
                onRegisterIntent = { _, _, _, _ -> },
                onBackToLoginIntent = {}
            )
        }

        composeTestRule.onNodeWithTag(REGISTER_VIEW_TEST_TAG)
            .assertIsDisplayed()
    }
}