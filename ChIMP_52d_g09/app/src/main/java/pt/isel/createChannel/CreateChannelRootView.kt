package pt.isel.createChannel

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import pt.isel.R
import pt.isel.ui.common.ErrorAlert

@Composable
fun CreateChannelRootView(viewModel: CreateChannelViewModel, onBackIntent: () -> Unit) {
    val screenState = viewModel.screenState.collectAsState().value
    when (screenState) {
        is CreateChannelScreenState.Displaying ->
            CreateChannelView(
                screenState.name,
                screenState.description,
                screenState.isPublic,
                true,
                { onBackIntent() },
                viewModel::createNewChannel
            )
        is CreateChannelScreenState.Loading ->
            CreateChannelView(
                null,
                null,
                false,
                false,
                { onBackIntent() },
                viewModel::createNewChannel
            )
        is CreateChannelScreenState.Error ->
            ErrorAlert(
                title = R.string.create_channel_error_title,
                message = R.string.create_channel_error_message,
                buttonText = R.string.create_channel_error_button_text
            ) {
                viewModel.resetErrorState()
            }
    }
}
