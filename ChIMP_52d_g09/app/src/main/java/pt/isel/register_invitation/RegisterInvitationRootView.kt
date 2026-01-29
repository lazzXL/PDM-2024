package pt.isel.register_invitation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import pt.isel.R
import pt.isel.ui.common.ErrorAlert

@Composable
fun RegisterInvitationRootView(viewModel: RegisterInvitationViewModel, onBackIntent: () -> Unit) {
    val screenState = viewModel.screenState.collectAsState().value
    when (screenState) {
        is RegisterInviteScreenState.Displaying ->
            RegisterInviteCodeView(
                screenState.code,
                true,
                { onBackIntent() },
                viewModel::loadNewInvitation
            )
        is RegisterInviteScreenState.Loading ->
            RegisterInviteCodeView(
                null,
                false,
                { onBackIntent() },
                viewModel::loadNewInvitation
            )
        is RegisterInviteScreenState.Error ->
            ErrorAlert(
                title = R.string.register_code_gen_error_title,
                message = R.string.register_code_gen_error_message,
                buttonText = R.string.register_code_gen_error_button_text
            ) {
                viewModel.resetErrorState()
            }
    }
}