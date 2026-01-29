package pt.isel.authentication

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import pt.isel.LoadingLoginView
import pt.isel.LoginView
import pt.isel.R
import pt.isel.authentication.views.RegisterView
import pt.isel.ui.common.ErrorAlert



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    viewModel: LoginViewModel,
    onAboutNavigate: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.app_name)) },
            )
        },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->

        val currentState = viewModel.screenState.collectAsState().value

        when (currentState) {
            is LoginScreenState.Login -> LoginView(
                onRegisterIntent = viewModel::getRegisterState ,
                onLoginIntent =  viewModel::getLogin,
                modifier = Modifier.padding(innerPadding)
            )
            is LoginScreenState.Register -> RegisterView(
                onRegisterIntent = viewModel::getRegistered,
                onBackToLoginIntent = viewModel::returnToLoginFromRegister,
                modifier = Modifier.padding(innerPadding)
            )
            is LoginScreenState.Loading -> LoadingLoginView(
                modifier = Modifier.padding(innerPadding)
            )
            is LoginScreenState.Loaded -> onAboutNavigate()

            is LoginScreenState.LoginError ->
                ErrorAlert(
                    title = R.string.register_code_gen_error_title,
                    message = R.string.login_error_message,
                    buttonText = R.string.register_code_gen_error_button_text
                ) {
                    viewModel.resetLoginErrorState()
                }
            is LoginScreenState.RegisterError ->
                ErrorAlert(
                    title = R.string.register_code_gen_error_title,
                    message = R.string.register_error_message,
                    buttonText = R.string.register_code_gen_error_button_text
                ) {
                    viewModel.resetRegisterErrorState()
                }
        }
    }
}

