package pt.isel.views

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import org.junit.Rule
import org.junit.Test
import pt.isel.home.settings.views.ABOUT_AUTHORS_VIEW_TEST_TAG
import pt.isel.home.settings.views.AUTHOR_NAME_TEST_TAG_PREFIX
import pt.isel.home.settings.views.AUTHOR_NUMBER_TEST_TAG_PREFIX
import pt.isel.home.settings.views.AboutAuthorsView
import pt.isel.home.settings.views.EMAIL_BUTTON_TEST_TAG_PREFIX
import pt.isel.home.settings.views.authors

class AboutAuthorsViewTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun aboutAuthorsView_displaysAuthorNames() {
        composeTestRule.setContent {
            AboutAuthorsView()
        }

        authors.forEachIndexed { index, _ ->
            composeTestRule.onNodeWithTag(AUTHOR_NAME_TEST_TAG_PREFIX + index)
                .assertIsDisplayed()
        }
    }

    @Test
    fun aboutAuthorsView_displaysAuthorNumbers() {
        composeTestRule.setContent {
            AboutAuthorsView()
        }

        authors.forEachIndexed { index, _ ->
            composeTestRule.onNodeWithTag(AUTHOR_NUMBER_TEST_TAG_PREFIX + index)
                .assertIsDisplayed()
        }
    }

    @Test
    fun aboutAuthorsView_displaysEmailButtons() {
        composeTestRule.setContent {
            AboutAuthorsView()
        }

        authors.forEachIndexed { index, _ ->
            composeTestRule.onNodeWithTag(EMAIL_BUTTON_TEST_TAG_PREFIX + index)
                .assertIsDisplayed()
        }
    }

    @Test
    fun aboutAuthorsView_hasCorrectTestTag() {
        composeTestRule.setContent {
            AboutAuthorsView()
        }

        composeTestRule.onNodeWithTag(ABOUT_AUTHORS_VIEW_TEST_TAG)
            .assertIsDisplayed()
    }
}