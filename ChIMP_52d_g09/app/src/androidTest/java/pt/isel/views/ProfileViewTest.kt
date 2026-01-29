package pt.isel.views

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import org.junit.Rule
import org.junit.Test
import pt.isel.domain.Email
import pt.isel.domain.User
import pt.isel.home.views.LOG_OUT_BUTTON_TEST_TAG
import pt.isel.home.views.PROFILE_VIEW_TEST_TAG
import pt.isel.home.views.ProfileView
import pt.isel.home.views.USER_EMAIL_TEST_TAG
import pt.isel.home.views.USER_NAME_TEST_TAG

class ProfileViewTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val testUser = User(
        id = 1u,
        name = "Test User",
        email = Email("testuser@example.com")
    )

    @Test
    fun profileView_displaysUserName() {
        composeTestRule.setContent {
            ProfileView(user = testUser)
        }

        composeTestRule.onNodeWithTag(USER_NAME_TEST_TAG)
            .assertIsDisplayed()
            .assertTextEquals(testUser.name)
    }

    @Test
    fun profileView_displaysUserEmail() {
        composeTestRule.setContent {
            ProfileView(user = testUser)
        }

        composeTestRule.onNodeWithTag(USER_EMAIL_TEST_TAG)
            .assertIsDisplayed()
            .assertTextEquals(testUser.email.email)
    }

    @Test
    fun profileView_displaysLogOutButton() {
        composeTestRule.setContent {
            ProfileView(user = testUser)
        }

        composeTestRule.onNodeWithTag(LOG_OUT_BUTTON_TEST_TAG)
            .assertIsDisplayed()
    }

    @Test
    fun profileView_hasCorrectTestTag() {
        composeTestRule.setContent {
            ProfileView(user = testUser)
        }

        composeTestRule.onNodeWithTag(PROFILE_VIEW_TEST_TAG)
            .assertIsDisplayed()
    }
}