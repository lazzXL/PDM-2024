package pt.isel.channel_invitation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import pt.isel.DependenciesContainer
import pt.isel.domain.ChIMPServices
import pt.isel.ui.theme.ChIMP_52d_g09Theme

const val CHANNEL_ID_INTENT_COMMUNICATION = "CHANNEL_ID"

class ChannelInvitationActivity : ComponentActivity() {

    private val chimpService: ChIMPServices by lazy {
        (application as DependenciesContainer).chimpService
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val channelId = intent.getIntExtra(CHANNEL_ID_INTENT_COMMUNICATION, -1).toUIntOrNull()

        if(channelId == null) {
            finish()
            return
        }

        val viewModel by viewModels<ChannelInvitationViewModel>(
            factoryProducer = {
                ChannelInvitationViewModelFactory(channelId, chimpService)
            }
        )
        enableEdgeToEdge()
        setContent {
            ChIMP_52d_g09Theme {
                ChannelInvitationRootView(
                    viewModel
                ) { finish() }
            }
        }
    }

    private fun Int.toUIntOrNull(): UInt? {
        return if (this >= 0) this.toUInt() else null
    }

}
