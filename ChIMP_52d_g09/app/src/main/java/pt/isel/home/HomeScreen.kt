package pt.isel.home

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import pt.isel.LoadingLoginView
import pt.isel.home.views.ChannelListView
import pt.isel.home.views.ProfileView
import pt.isel.home.views.PublicChannelAvailableView
import pt.isel.R
import pt.isel.domain.Channel
import pt.isel.home.views.TopBarChimp
import pt.isel.ui.common.ErrorAlert
import java.util.UUID


@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    onAboutChannelNavigate: (Channel) -> Unit = {},
    onAboutSettingsNavigate: () -> Unit = {},
    navigateToLogin: () -> Unit,
    navigateToCreateChannel: () -> Unit,
) {
    val screenState = viewModel.screenState.collectAsState().value

    Scaffold(
        bottomBar = {
            BottomAppBar(
                containerColor = Color.LightGray
            ) {
                Row(
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxSize()
                ) {
                    BottomMenuBar("Canais", R.drawable.channel_icon, viewModel::loadMyChannels , Modifier.weight(1f))
                    VerticalDivider(thickness = 4.dp)
                    BottomMenuBar("Públicos", R.drawable.search_public_icon, viewModel::loadPublicChannels , Modifier.weight(1f))
                    VerticalDivider(thickness = 4.dp)
                    BottomMenuBar("Perfil", R.drawable.profile_icon, viewModel::getProfileState , Modifier.weight(1f))
                }
            }
        },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {

            TopBarChimp(
                onNavigateToSettingsIntent = viewModel::getSettingsState
            )

            when (screenState) {
                is HomeScreenState.PublicChannels -> PublicChannelAvailableView(
                    { ch : Channel -> viewModel.joinChannel(ch) },
                    screenState.channels,
                    Modifier.padding(innerPadding)
                )
                is HomeScreenState.MyChannels -> ChannelListView(
                    { inv : UUID -> viewModel.joinPrivateChannel(inv) },
                    screenState.channels,
                    changeScreen = {ch -> onAboutChannelNavigate(ch)},
                    navigateToCreateChannel,
                )
                is HomeScreenState.Profile -> ProfileView(
                    logOutIntent = { viewModel.logout { navigateToLogin() } },
                    user = screenState.user
                )
                is HomeScreenState.Settings -> onAboutSettingsNavigate()
                is HomeScreenState.InitialLoading,
                is HomeScreenState.Initialized,
                is HomeScreenState.Loading -> LoadingLoginView()
                is HomeScreenState.Error -> ErrorAlert(
                    title = R.string.register_code_gen_error_title,
                    message = R.string.fail_fetch,
                    buttonText = R.string.register_code_gen_error_button_text
                ) {
                    viewModel.resetErrorState()
                }
            }
        }
    }
}



@OptIn(ExperimentalFoundationApi::class)
@Composable
fun BottomMenuBar(
    text: String,
    image: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .combinedClickable(
                onClick = onClick,
            )
            .padding(8.dp)
    ) {
        Image(
            painter = painterResource(image),
            contentDescription = "",
            modifier = Modifier.size(30.dp)
        )
        Text(text)
    }
}

