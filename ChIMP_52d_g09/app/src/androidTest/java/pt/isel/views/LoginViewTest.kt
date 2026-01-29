package pt.isel.views

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import org.junit.Rule
import org.junit.Test
import pt.isel.LOGIN_BUTTON_TEST_TAG
import pt.isel.LOGIN_VIEW_TEST_TAG
import pt.isel.LoginView
import pt.isel.PASSWORD_TEXT_FIELD_TEST_TAG
import pt.isel.REGISTER_TEXT_TEST_TAG
import pt.isel.USERNAME_TEXT_FIELD_TEST_TAG

class LoginViewTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun loginView_displaysUsernameTextField() {
        composeTestRule.setContent {
            LoginView(
                onRegisterIntent = {},
                onLoginIntent = { _, _ -> }
            )
        }

        composeTestRule.onNodeWithTag(USERNAME_TEXT_FIELD_TEST_TAG)
            .assertIsDisplayed()
    }

    @Test
    fun loginView_displaysPasswordTextField() {
        composeTestRule.setContent {
            LoginView(
                onRegisterIntent = {},
                onLoginIntent = { _, _ -> }
            )
        }

        composeTestRule.onNodeWithTag(PASSWORD_TEXT_FIELD_TEST_TAG)
            .assertIsDisplayed()
    }

    @Test
    fun loginView_displaysLoginButton() {
        composeTestRule.setContent {
            LoginView(
                onRegisterIntent = {},
                onLoginIntent = { _, _ -> }
            )
        }

        composeTestRule.onNodeWithTag(LOGIN_BUTTON_TEST_TAG)
            .assertIsDisplayed()
    }

    @Test
    fun loginView_displaysRegisterText() {
        composeTestRule.setContent {
            LoginView(
                onRegisterIntent = {},
                onLoginIntent = { _, _ -> }
            )
        }

        composeTestRule.onNodeWithTag(REGISTER_TEXT_TEST_TAG)
            .assertIsDisplayed()
    }

    @Test
    fun loginView_hasCorrectTestTag() {
        composeTestRule.setContent {
            LoginView(
                onRegisterIntent = {},
                onLoginIntent = { _, _ -> }
            )
        }

        composeTestRule.onNodeWithTag(LOGIN_VIEW_TEST_TAG)
            .assertIsDisplayed()
    }
}