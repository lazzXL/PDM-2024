package pt.isel.register_invitation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import pt.isel.domain.ChIMPServices
import pt.isel.http.FakeApiAccess


sealed interface RegisterInviteScreenState {
    data class Displaying(val code: String? = null) : RegisterInviteScreenState
    data object Error: RegisterInviteScreenState
    data object Loading: RegisterInviteScreenState
}

class RegisterInvitationViewModel (
    private val service: ChIMPServices = FakeApiAccess(),
    initialState: RegisterInviteScreenState = RegisterInviteScreenState.Displaying()
): ViewModel() {

    private val _screenState = MutableStateFlow(initialState)
    val screenState: StateFlow<RegisterInviteScreenState> = _screenState.asStateFlow()

    fun loadNewInvitation(): Job?{
        if (_screenState.value !is RegisterInviteScreenState.Displaying) {
            return null
        }

        _screenState.value = RegisterInviteScreenState.Loading

        return viewModelScope.launch {
            try{
                val invitation = service.createRegisterInvitation()
                _screenState.value = RegisterInviteScreenState.Displaying( invitation.code.toString())
            } catch(e: Throwable){
                _screenState.value = RegisterInviteScreenState.Error
            }
        }
    }

    fun resetErrorState() {
        _screenState.value = RegisterInviteScreenState.Displaying()
    }

}

@Suppress("UNCHECKED_CAST")
class RegisterInvitationViewModelFactory(
    private val services: ChIMPServices = FakeApiAccess(),
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return RegisterInvitationViewModel(services) as T
    }
}