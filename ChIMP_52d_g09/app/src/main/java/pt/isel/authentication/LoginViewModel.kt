package pt.isel.authentication

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

import pt.isel.domain.ChIMPServices
import pt.isel.domain.UserInfo
import pt.isel.domain.UserInfoRepository
import pt.isel.http.FakeApiAccess
import java.util.UUID


sealed interface LoginScreenState {
    data object Login : LoginScreenState
    data object Register : LoginScreenState
    data object Loading : LoginScreenState
    data object Loaded : LoginScreenState
    data object LoginError : LoginScreenState
    data object RegisterError : LoginScreenState
}

class LoginViewModel(
    initialState: LoginScreenState = LoginScreenState.Login,
    private val userRepo: UserInfoRepository,
    private val service: ChIMPServices = FakeApiAccess(),
) : ViewModel() {

    private val _screenState = MutableStateFlow(initialState)
    val screenState: StateFlow<LoginScreenState> = _screenState.asStateFlow()

    fun getRegisterState(){
        if (_screenState.value is LoginScreenState.Login) {
            _screenState.value = LoginScreenState.Register
        }
    }

    fun getLogin(
        name : String,
        password : String
    ) : Job?{
        if (_screenState.value is LoginScreenState.Login) {
            _screenState.value = LoginScreenState.Loading
        }
        return viewModelScope.launch {
            try {
                val token = service.login(name, password)
                val me = service.fetchMyInfo(token)
                userRepo.updateUserInfo(UserInfo(me.id, me.name, token))
                _screenState.value = LoginScreenState.Loaded
            }
            catch(e : Throwable){
                _screenState.value = LoginScreenState.LoginError
            }
        }
    }

    fun resetLoginErrorState(){
        _screenState.value = LoginScreenState.Login
    }

    fun getRegistered(
        invitation : UUID,
        name: String,
        email: String,
        password: String
    ) : Job?{
        if (_screenState.value !is LoginScreenState.Register) {
            return null
        }
        return viewModelScope.launch {
            try{
                service.register(invitation, name, email, password)
                _screenState.value = LoginScreenState.Login
            }
            catch (e: Throwable){
                _screenState.value = LoginScreenState.RegisterError
            }
        }
    }

    fun resetRegisterErrorState(){
        _screenState.value = LoginScreenState.Register
    }

    fun returnToLoginFromRegister(){
        if (_screenState.value is LoginScreenState.Register) {
            _screenState.value = LoginScreenState.Login
        }
    }


}

@Suppress("UNCHECKED_CAST")
class LoginViewModelFactory(private val service: ChIMPServices, private val userRepo: UserInfoRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return LoginViewModel(service = service, userRepo = userRepo) as T
    }
}
