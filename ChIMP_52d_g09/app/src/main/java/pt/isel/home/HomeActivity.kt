package pt.isel.home

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import pt.isel.DependenciesContainer
import pt.isel.MainActivity
import pt.isel.authentication.LoginActivity
import pt.isel.channel.ChannelActivity
import pt.isel.channel.ChannelParcelize
import pt.isel.createChannel.CreateChannelActivity
import pt.isel.domain.ChIMPServices
import pt.isel.domain.Channel
import pt.isel.domain.UserInfoRepository
import pt.isel.home.settings.SettingsActivity
import pt.isel.home.settings.SettingsViewModel
import pt.isel.ui.theme.ChIMP_52d_g09Theme


class HomeActivity : ComponentActivity() {

    private val navigateToSettingsIntent : Intent by lazy{
        Intent(this, SettingsActivity::class.java)
    }

    private val navigateToCreateChannelIntent : Intent by lazy{
        Intent(this, CreateChannelActivity::class.java)
    }

    private val chimpService: ChIMPServices by lazy {
        (application as DependenciesContainer).chimpService
    }

    private fun navigateToChannelIntent(ch: Channel){
        val channel = ChannelParcelize.fromChannel(ch)
        val intent = Intent(this, ChannelActivity::class.java).apply {
            putExtra("CHANNEL", channel)
        }
        startActivity(intent)
    }

    private fun navigateToLogin() {
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }

    private val userInfoRepository: UserInfoRepository by lazy {
        (application as DependenciesContainer).userInfoRepository
    }

    private val viewModel by viewModels<HomeViewModel>(
        factoryProducer = {
            HomeViewModelFactory(
                chimpService,
                userInfoRepository,
            )
        }
     )


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        viewModel.loadMyChannels()
        setContent {
            ChIMP_52d_g09Theme {
                HomeScreen(
                    viewModel,
                    onAboutChannelNavigate = { ch -> navigateToChannelIntent(ch) },
                    onAboutSettingsNavigate = { startActivity(navigateToSettingsIntent) },
                    { navigateToLogin() },
                    { startActivity(navigateToCreateChannelIntent)}
                )
            }
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.loadMyChannels()
    }
}
