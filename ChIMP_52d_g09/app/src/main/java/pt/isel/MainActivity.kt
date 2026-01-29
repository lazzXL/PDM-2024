package pt.isel

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import kotlinx.coroutines.delay
import pt.isel.authentication.LoginActivity
import pt.isel.domain.ChIMPServices
import pt.isel.domain.UserInfoRepository
import pt.isel.home.HomeActivity

class MainActivity : ComponentActivity() {

    private val userInfoRepository: UserInfoRepository by lazy {
        (application as DependenciesContainer).userInfoRepository
    }

    private val chimpService: ChIMPServices by lazy {
        (application as DependenciesContainer).chimpService
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MainActivityContent(
                checkTokenValidity = { checkTokenValidity() },
                navigateToHome = { navigateToHome() },
                navigateToAuthentication = { navigateToAuthentication() }
            )
        }
    }


    private suspend fun checkTokenValidity(): Boolean {
        val userInfo = userInfoRepository.getUserInfo()
        val token = userInfo?.token
        return if (token.isNullOrEmpty()) {
            delay(3000)
            false
        } else {
            try{
                val user = chimpService.fetchMyInfo(token)
                true
            } catch (e: Throwable){
                false
            }
        }
    }

    private fun navigateToHome() {
        startActivity(Intent(this, HomeActivity::class.java))
        finish()
    }

    private fun navigateToAuthentication() {
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
}

