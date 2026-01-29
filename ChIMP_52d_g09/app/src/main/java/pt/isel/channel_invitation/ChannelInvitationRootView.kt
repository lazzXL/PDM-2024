package pt.isel.channel_invitation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import pt.isel.R
import pt.isel.ui.common.ErrorAlert

@Composable
fun ChannelInvitationRootView(viewModel: ChannelInvitationViewModel, onBackIntent: () -> Unit) {
    val screenState = viewModel.screenState.collectAsState().value
    when (screenState) {
        is ChannelInviteScreenState.Displaying ->
            ChannelInviteCodeView(
                screenState.code,
                true,
                { onBackIntent() },
                { perm -> viewModel.loadNewInvitation(perm) }
            )
        is ChannelInviteScreenState.Loading ->
            ChannelInviteCodeView(
                null,
                false,
                { onBackIntent() },
                { perm -> viewModel.loadNewInvitation(perm) }
            )
        is ChannelInviteScreenState.Error ->
            ErrorAlert(
                title = R.string.register_code_gen_error_title,
                message = R.string.register_code_gen_error_message,
                buttonText = R.string.register_code_gen_error_button_text
            ) {
                viewModel.resetErrorState()
            }
    }
}