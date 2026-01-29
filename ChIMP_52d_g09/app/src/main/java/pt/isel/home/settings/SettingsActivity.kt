package pt.isel.home.settings

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import pt.isel.home.HomeActivity
import pt.isel.register_invitation.RegisterInvitationActivity
import pt.isel.ui.theme.ChIMP_52d_g09Theme

class SettingsActivity : ComponentActivity() {

    private val navigateToHomeIntent : Intent by lazy{
        Intent(this, HomeActivity::class.java)
    }

    private val navigateToRegisterInvIntent : Intent by lazy{
        Intent(this, RegisterInvitationActivity::class.java)
    }


    private val viewModel by viewModels<SettingsViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ChIMP_52d_g09Theme {
                SettingsScreen(
                    viewModel,
                    onAboutNavigate = { startActivity(navigateToHomeIntent) },
                    onInvitationNavigate = { startActivity(navigateToRegisterInvIntent)}
                )
            }
        }
    }
}
