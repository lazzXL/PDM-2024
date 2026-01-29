package pt.isel.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import pt.isel.domain.ChIMPServices
import pt.isel.domain.Channel
import pt.isel.domain.User
import pt.isel.domain.UserInfoRepository
import java.util.UUID

/**
 * The screen's possible states.
 */
sealed interface HomeScreenState {
    data object Initialized: HomeScreenState
    data object InitialLoading: HomeScreenState
    data object Error: HomeScreenState
    data class MyChannels(val channels: List<Channel>) : HomeScreenState
    data class PublicChannels(val channels: List<Channel>) : HomeScreenState
    data object Settings : HomeScreenState
    data class Profile(val user: User) : HomeScreenState
    data object Loading : HomeScreenState
}

class HomeViewModel(
    private val service: ChIMPServices,
    private val repo : UserInfoRepository,
    initialState: HomeScreenState = HomeScreenState.Initialized
) : ViewModel() {

    private val _screenState = MutableStateFlow(initialState)
    val screenState: StateFlow<HomeScreenState> = _screenState.asStateFlow()

    fun loadMyChannels(): Job?{
        _screenState.value = HomeScreenState.Loading

        return viewModelScope.launch {
            _screenState.value = try {
                val channels = service.fetchJoinedChannels()
                HomeScreenState.MyChannels(channels)
            } catch (e: Throwable){
                HomeScreenState.Error
            }
        }
    }

    fun loadPublicChannels(): Job?{
        if (_screenState.value is HomeScreenState.PublicChannels) {
            return null
        }

        _screenState.value = HomeScreenState.Loading

        return viewModelScope.launch {
            _screenState.value = try {
                val channels = service.fetchPublicChannels()
                HomeScreenState.PublicChannels(channels)
            } catch (e: Throwable){
                HomeScreenState.Error
            }
        }
    }

    fun getSettingsState() {
        if (screenState.value !is HomeScreenState.Settings) {
            _screenState.value = HomeScreenState.Settings
        }
    }

    fun getProfileState() {
        viewModelScope.launch {
            val token = repo.getUserInfo()?.token!!
            try {
                val user = service.fetchMyInfo(token)
                _screenState.value = HomeScreenState.Profile(user)
            }
            catch (e : Throwable){
                _screenState.value = HomeScreenState.Error
            }
        }
    }

    fun logout(navigateToLogin: () -> Unit) {
        _screenState.value = HomeScreenState.Loading
        viewModelScope.launch {
            repo.clearUserInfo()
            navigateToLogin()
        }
    }

    fun joinChannel(channel: Channel){
        viewModelScope.launch {
            try {
                service.joinPublicChannel(channel.id)
                loadMyChannels()
            }
            catch (e : Throwable){
                _screenState.value = HomeScreenState.Error
            }
        }
    }

    fun joinPrivateChannel(invitation : UUID){
        viewModelScope.launch {
            try {
                service.joinChannelByInvite(invitation)
                loadMyChannels()
            }
            catch (e : Throwable){
                _screenState.value = HomeScreenState.Error
            }
        }
    }

    fun resetErrorState(){
        loadPublicChannels()
    }


}

@Suppress("UNCHECKED_CAST")
class HomeViewModelFactory(
    private val service: ChIMPServices,
    private val userRepo: UserInfoRepository,
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return HomeViewModel(service, userRepo) as T
    }
}