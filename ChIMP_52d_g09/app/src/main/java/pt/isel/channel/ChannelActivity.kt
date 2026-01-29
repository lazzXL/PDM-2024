package pt.isel.channel

import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.annotation.RequiresApi
import pt.isel.DependenciesContainer
import pt.isel.channel_invitation.CHANNEL_ID_INTENT_COMMUNICATION
import pt.isel.channel_invitation.ChannelInvitationActivity
import pt.isel.domain.ChIMPServices
import pt.isel.domain.Channel
import pt.isel.domain.UserInfoRepository
import pt.isel.domain.Visibility
import pt.isel.ui.theme.ChIMP_52d_g09Theme

const val CHANNEL_INTENT_COMMUNICATION = "CHANNEL"

class ChannelActivity : ComponentActivity() {

    private val userInfoRepository: UserInfoRepository by lazy {
        (application as DependenciesContainer).userInfoRepository
    }

    private val chimpService: ChIMPServices by lazy {
        (application as DependenciesContainer).chimpService
    }

    private fun navigateToChannelInvitationIntent(channelId: UInt){
        val intent = Intent(this, ChannelInvitationActivity::class.java).apply {
            putExtra(CHANNEL_ID_INTENT_COMMUNICATION, channelId.toInt())
        }
        startActivity(intent)
    }

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val channel: ChannelParcelize? = intent.getParcelableExtra(CHANNEL_INTENT_COMMUNICATION, ChannelParcelize::class.java)
        if(channel == null) {
            finish()
            return
        }

        val viewModel by viewModels<ChannelViewModel>(
            factoryProducer = {
                ChannelViewModelFactory(
                    chimpService,
                    userInfoRepository,
                    channel.toChannel()
                )
            }
        )
        enableEdgeToEdge()
        viewModel.loadData()
        setContent {
            ChIMP_52d_g09Theme {
                ChannelScreen(
                    viewModel,
                    { channelId -> navigateToChannelInvitationIntent(channelId) },
                ) { finish() }
            }
        }
    }
}
