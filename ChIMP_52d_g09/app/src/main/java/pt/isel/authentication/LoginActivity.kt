package pt.isel.authentication

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import pt.isel.DependenciesContainer
import pt.isel.domain.ChIMPServices
import pt.isel.domain.UserInfoRepository
import pt.isel.home.HomeActivity
import pt.isel.ui.theme.ChIMP_52d_g09Theme

class LoginActivity : ComponentActivity() {

    private fun navigateToHome() {
        startActivity(Intent(this, HomeActivity::class.java))
        finish()
    }

    private val userInfoRepository: UserInfoRepository by lazy {
        (application as DependenciesContainer).userInfoRepository
    }

    private val chimpService: ChIMPServices by lazy {
        (application as DependenciesContainer).chimpService
    }


    private val viewModel by viewModels<LoginViewModel>(
        factoryProducer = {
            LoginViewModelFactory(chimpService,userInfoRepository)
        }
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ChIMP_52d_g09Theme {
                LoginScreen(
                    viewModel,
                    onAboutNavigate = { navigateToHome() }
                )
            }
        }
    }
}
