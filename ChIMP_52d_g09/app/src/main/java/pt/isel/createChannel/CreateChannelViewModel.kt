package pt.isel.createChannel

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

sealed interface CreateChannelScreenState {
    data class Displaying(
        val name: String? = null,
        val description: String? = null,
        val isPublic: Boolean = false
    ) : CreateChannelScreenState
    data object Error : CreateChannelScreenState
    data object Loading : CreateChannelScreenState
}

class CreateChannelViewModel(
    private val service: ChIMPServices = FakeApiAccess(),
    initialState: CreateChannelScreenState = CreateChannelScreenState.Displaying()
) : ViewModel() {

    private val _screenState = MutableStateFlow(initialState)
    val screenState: StateFlow<CreateChannelScreenState> = _screenState.asStateFlow()

    fun createNewChannel(name: String, description: String, isPublic: Boolean): Job? {
        if (_screenState.value !is CreateChannelScreenState.Displaying) {
            return null
        }

        _screenState.value = CreateChannelScreenState.Loading

        return viewModelScope.launch {
            try {
                service.createChannel(name, description, isPublic)
                _screenState.value = CreateChannelScreenState.Displaying()
            } catch (e: Throwable) {
                _screenState.value = CreateChannelScreenState.Error
            }
        }
    }

    fun resetErrorState() {
        _screenState.value = CreateChannelScreenState.Displaying()
    }
}

@Suppress("UNCHECKED_CAST")
class CreateChannelViewModelFactory(
    private val services: ChIMPServices = FakeApiAccess(),
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return CreateChannelViewModel(services) as T
    }
}
