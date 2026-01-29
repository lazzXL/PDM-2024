package pt.isel.channel_invitation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import pt.isel.domain.ChIMPServices
import pt.isel.domain.Permission
import pt.isel.http.FakeApiAccess


sealed interface ChannelInviteScreenState {
    data class Displaying(val code: String? = null) : ChannelInviteScreenState
    data object Error: ChannelInviteScreenState
    data object Loading: ChannelInviteScreenState
}

class ChannelInvitationViewModel (
    private val channelId: UInt,
    private val service: ChIMPServices = FakeApiAccess(),
    initialState: ChannelInviteScreenState = ChannelInviteScreenState.Displaying()
): ViewModel() {

    private val _screenState = MutableStateFlow(initialState)
    val screenState: StateFlow<ChannelInviteScreenState> = _screenState.asStateFlow()

    fun loadNewInvitation(permission: Permission): Job?{
        if (_screenState.value !is ChannelInviteScreenState.Displaying) {
            return null
        }

        _screenState.value = ChannelInviteScreenState.Loading

        return viewModelScope.launch {
            try{
                val invitation = service.createChannelInvitation(channelId,permission)
                _screenState.value = ChannelInviteScreenState.Displaying( invitation.code.toString())
            } catch(e: Throwable){
                _screenState.value = ChannelInviteScreenState.Error
            }
        }
    }

    fun resetErrorState() {
        if (_screenState.value is ChannelInviteScreenState.Error) {
            _screenState.value = ChannelInviteScreenState.Displaying()
        }
    }

}

@Suppress("UNCHECKED_CAST")
class ChannelInvitationViewModelFactory(
    private val channelId: UInt = 1u,
    private val services: ChIMPServices = FakeApiAccess(),
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return ChannelInvitationViewModel(channelId, services) as T
    }
}