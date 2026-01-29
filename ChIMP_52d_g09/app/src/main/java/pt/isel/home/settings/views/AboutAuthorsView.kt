package pt.isel.home.settings.views

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pt.isel.R

const val ABOUT_AUTHORS_VIEW_TEST_TAG = "AboutAuthorsView"
const val AUTHOR_NAME_TEST_TAG_PREFIX = "AuthorName_"
const val AUTHOR_NUMBER_TEST_TAG_PREFIX = "AuthorNumber_"
const val EMAIL_BUTTON_TEST_TAG_PREFIX = "EmailButton_"

data class AuthorWithEmail(
    val name: String,
    val number: Int,
    val email: String
)

val authors = listOf(
    AuthorWithEmail("Tiago Adriano", 50968, "a50968@alunos.isel.pt"),
    AuthorWithEmail("Tomás Silva", 50458, "a50458@alunos.isel.pt"),
    AuthorWithEmail("Gabriel Lemos", 50997, "a50997@alunos.isel.pt")
)

val authorTitleSize = 30.sp
val authorInfoTextSpacer = 4.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutAuthorsView(
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag(ABOUT_AUTHORS_VIEW_TEST_TAG),
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            Text(
                text = stringResource(R.string.aboutAuthorsPageTitle),
                fontSize = authorTitleSize
            )
            authors.forEachIndexed { index, author ->
                Row(
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        verticalArrangement = Arrangement.SpaceEvenly,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = stringResource(R.string.aboutAuthorsName) + " " + author.name,
                            modifier = Modifier.testTag(AUTHOR_NAME_TEST_TAG_PREFIX + index)
                        )
                        Spacer(modifier = Modifier.height(authorInfoTextSpacer))
                        Text(
                            text = stringResource(R.string.aboutAuthorsAge) + " " + author.number.toString(),
                            modifier = Modifier.testTag(AUTHOR_NUMBER_TEST_TAG_PREFIX + index)
                        )
                        Spacer(modifier = Modifier.height(authorInfoTextSpacer))
                        Spacer(modifier = Modifier.height(authorInfoTextSpacer))
                        Row(
                            horizontalArrangement = Arrangement.SpaceAround
                        ) {
                            val context = LocalContext.current
                            IconButton(
                                onClick = {
                                    val emailIntent = Intent(Intent.ACTION_SENDTO).apply {
                                        data = Uri.parse("mailto:${author.email}")
                                    }
                                    context.startActivity(emailIntent)
                                },
                                modifier = Modifier.testTag(EMAIL_BUTTON_TEST_TAG_PREFIX + index)
                            ) {
                                Icon(Icons.Filled.Email, contentDescription = "Send Email")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AboutAuthorsPreview() {
    AboutAuthorsView()
}