package pt.isel.channel

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import pt.isel.R
import pt.isel.channel.views.ChannelDetailsView
import pt.isel.channel.views.ChannelInviteCodeView
import pt.isel.channel.views.ChannelLoadingView
import pt.isel.channel.views.ChannelMessagesView
import pt.isel.channel.views.InviteCodeView
import pt.isel.domain.Channel
import pt.isel.domain.Email
import pt.isel.domain.Participant
import pt.isel.domain.Permission
import pt.isel.domain.User
import pt.isel.domain.Visibility
import pt.isel.ui.common.ErrorAlert

val initChannel = Channel(1u,"Channel 1","Channel 1 description", 1u, Visibility.PUBLIC)

val initParticipants = List<Participant>(25){
    Participant(
        it.toUInt(),
        User( it.toUInt() , "User" + it, Email("email@email.com") ),
        Channel(1u, "Channel 1", "Channel 1 description", 1u, Visibility.PUBLIC),
        if(it%2==0) Permission.READ_ONLY else Permission.READ_WRITE
    )
}


@Composable
fun ChannelScreen(
    viewModel: ChannelViewModel,
    onChannelInvitationNav: (UInt) -> Unit,
    onAboutHomeNavigate : () -> Unit = {}
) {
    val screenState = viewModel.screenState.collectAsState().value
    when (screenState) {
        is ChannelScreenState.DisplayMessages ->
            ChannelMessagesView(
                screenState,
                onGetChannelDetailsIntent = { lazyListState -> viewModel.getChannelDetails(lazyListState)},
                onMessageChangeIntent = { message -> viewModel.updateMessageInput(message)},
                onSendMessageIntent = viewModel::sendMessage,
                onReturnIntent = onAboutHomeNavigate,
                onLoadMoreMessagesIntent = { lazyListState -> viewModel.loadMoreMessages(lazyListState)},
            )
        is ChannelScreenState.DisplayDetails ->
            ChannelDetailsView(
                screenState.prevState.channel,
                screenState.prevState.participants,
                true,
                viewModel::returnToChannelMessages,
                {id -> onChannelInvitationNav(id)},
                viewModel::exitChannel
            )
        is ChannelScreenState.SendingMessage ->
            ChannelMessagesView(
                screenState.prevState,
                onGetChannelDetailsIntent = { lazyListState -> viewModel.getChannelDetails(lazyListState)},
                onMessageChangeIntent = { message -> viewModel.updateMessageInput(message)},
                onSendMessageIntent = viewModel::sendMessage,
                onReturnIntent = onAboutHomeNavigate,
                onLoadMoreMessagesIntent = { lazyListState -> viewModel.loadMoreMessages(lazyListState)},
                false
            )
        is ChannelScreenState.Initialized,
        is ChannelScreenState.Loading -> ChannelLoadingView()
        is ChannelScreenState.Error ->
            ErrorAlert(
                title = R.string.register_code_gen_error_title,
                message = R.string.channel_error_message,
                buttonText = R.string.channel_error_button_text
            ) {
                onAboutHomeNavigate()
            }
        is ChannelScreenState.Exited -> {
            onAboutHomeNavigate()
        }
    }

}
