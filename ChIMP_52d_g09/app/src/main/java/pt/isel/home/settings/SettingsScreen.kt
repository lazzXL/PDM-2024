package pt.isel.home.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import pt.isel.ui.theme.ChIMP_52d_g09Theme
import pt.isel.home.settings.views.AboutAuthorsView
import pt.isel.home.settings.views.SettingsView
import pt.isel.home.views.TopBarChimp


@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel,
    onAboutNavigate: () -> Unit = {},
    onInvitationNavigate: () -> Unit = {},

) {
    val screenState = viewModel.screenState.collectAsState().value

    Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {

            TopBarChimp(
                (if (screenState != SettingsState.SettingsHome) {
                    viewModel::returnToSettingsHome
                }
                else null),
                null,
                onAboutNavigate
            )

            when (screenState) {
                is SettingsState.SettingsHome ->
                    SettingsView(
                        onCreateAnInvitationIntent = onInvitationNavigate,
                        onAboutAuthorsIntent = viewModel::getAboutAuthorsPage
                    )
                is SettingsState.AboutAuthors -> AboutAuthorsView()
            }
    }
}





@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SettingsScreenPreview() {
    ChIMP_52d_g09Theme  {
        SettingsScreen(viewModel = SettingsViewModel())
    }
}