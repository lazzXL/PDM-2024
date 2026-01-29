package pt.isel.createChannel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import pt.isel.DependenciesContainer
import pt.isel.domain.ChIMPServices
import pt.isel.ui.theme.ChIMP_52d_g09Theme

class CreateChannelActivity : ComponentActivity() {

    private val chimpService: ChIMPServices by lazy {
        (application as DependenciesContainer).chimpService
    }

    private val viewModel by viewModels<CreateChannelViewModel>(
        factoryProducer = {
            CreateChannelViewModelFactory(chimpService)
        }
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ChIMP_52d_g09Theme {
                CreateChannelRootView(
                    viewModel
                ) { finish() }
            }
        }
    }
}
