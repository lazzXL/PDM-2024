package pt.isel.channel

import androidx.compose.foundation.lazy.LazyListState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import pt.isel.channel.views.ScrollInfo
import pt.isel.domain.ChIMPServices
import pt.isel.domain.Channel
import pt.isel.domain.Message
import pt.isel.domain.Participant
import pt.isel.domain.UserInfo
import pt.isel.domain.UserInfoRepository
import pt.isel.http.FakeApiAccess


const val DEFAULT_NUM_OF_MESSAGES_LOADED = 20

sealed interface ChannelScreenState {
    data object Initialized: ChannelScreenState
    data object Loading: ChannelScreenState
    data object Error: ChannelScreenState
    data object Exited: ChannelScreenState
    data class DisplayMessages(val channel:Channel, val messages: List<Message>, val participants: List<Participant>, val currentMessage: String, val moreUnloadedMessagesExist: Boolean, val scrollInfo: ScrollInfo = ScrollInfo(), val user: UserInfo): ChannelScreenState
    data class SendingMessage(val prevState: DisplayMessages): ChannelScreenState
    data class DisplayDetails(val prevState: DisplayMessages): ChannelScreenState
}


class ChannelViewModel(
    private val service: ChIMPServices = FakeApiAccess(),
    private val userInfoRepo: UserInfoRepository,
    private val channel: Channel,
) : ViewModel() {

    private val _screenState = MutableStateFlow<ChannelScreenState>(ChannelScreenState.Initialized)
    val screenState: StateFlow<ChannelScreenState> = _screenState.asStateFlow()


    fun loadData(): Job? {
        if (_screenState.value !is ChannelScreenState.Initialized) {
            return null
        }

        _screenState.value = ChannelScreenState.Loading

        return viewModelScope.launch {
            _screenState.value = try {

                val messages = service.fetchMessages(channel.id)
                val participants = service.fetchParticipants(channel.id)
                val user = userInfoRepo.getUserInfo() ?: throw Exception()
                ChannelScreenState.DisplayMessages(
                    channel,
                    messages,
                    participants,
                    "",
                    messages.size == DEFAULT_NUM_OF_MESSAGES_LOADED,
                    user = user
                )
            } catch (e: Throwable){
                ChannelScreenState.Error
            }
        }
    }

    fun getChannelDetails(lazyListState: LazyListState){
        val currentState = _screenState.value
        if (currentState is ChannelScreenState.DisplayMessages) {
            val scrollInfo = ScrollInfo(
                index = lazyListState.firstVisibleItemIndex,
                offset = lazyListState.firstVisibleItemScrollOffset
            )
            _screenState.value = ChannelScreenState.DisplayDetails(currentState.copy(scrollInfo = scrollInfo))
        }
    }

    fun returnToChannelMessages() {
        val currentState = _screenState.value
        if (currentState is ChannelScreenState.DisplayDetails) {
            _screenState.value = currentState.prevState
        }
    }

    fun updateMessageInput(newMessage: String) {
        val currentState = _screenState.value
        if (currentState is ChannelScreenState.DisplayMessages) {
            _screenState.value = currentState.copy(currentMessage = newMessage)
        }
    }

    fun sendMessage(): Job?{
        val currentState = _screenState.value
        if (currentState !is ChannelScreenState.DisplayMessages) {
            return null
        }

        _screenState.value = ChannelScreenState.SendingMessage(currentState)

        return viewModelScope.launch {
            val message = service.createMessage(currentState.currentMessage, channel.id)
            _screenState.value = currentState.copy(messages = listOf(message) + currentState.messages, currentMessage = "")
        }
    }

    fun loadMoreMessages(lazyListState: LazyListState): Job?{
        val currentState = _screenState.value
        if (currentState !is ChannelScreenState.DisplayMessages) {
            return null
        }

        return viewModelScope.launch {
            val scrollInfo = ScrollInfo(
                index = lazyListState.firstVisibleItemIndex,
                offset = lazyListState.firstVisibleItemScrollOffset
            )
            val messages = service.fetchMessages(channel.id, DEFAULT_NUM_OF_MESSAGES_LOADED, currentState.messages.size)
            val anymoreUnloadedMessages = messages.isNotEmpty() && messages.size % DEFAULT_NUM_OF_MESSAGES_LOADED == 0
            _screenState.value = currentState.copy(messages = currentState.messages + messages, moreUnloadedMessagesExist = anymoreUnloadedMessages, scrollInfo = scrollInfo)
        }
    }

    fun exitChannel() {
        viewModelScope.launch {
            try {
                service.leaveChannel(channel.id)
                _screenState.value = ChannelScreenState.Exited
            } catch (e: Throwable) {
                _screenState.value = ChannelScreenState.Error
            }
        }

    }
}

@Suppress("UNCHECKED_CAST")
class ChannelViewModelFactory(
    private val service: ChIMPServices,
    private val userRepo: UserInfoRepository,
    private val channel: Channel
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return ChannelViewModel(service, userInfoRepo =  userRepo, channel = channel) as T
    }
}