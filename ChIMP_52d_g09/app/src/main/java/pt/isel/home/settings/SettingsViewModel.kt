package pt.isel.home.settings

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow


sealed interface SettingsState{
    data object SettingsHome : SettingsState
    data object AboutAuthors : SettingsState
}

class SettingsViewModel (
    initialState: SettingsState = SettingsState.SettingsHome,
): ViewModel(){

    private val _screenState = MutableStateFlow<SettingsState>(initialState)
    val screenState: StateFlow<SettingsState> = _screenState.asStateFlow()

    fun getAboutAuthorsPage(){
        val currentState = screenState.value
        if (currentState is SettingsState.SettingsHome){
            _screenState.value = SettingsState.AboutAuthors
        }
    }

    fun returnToSettingsHome(){
        val currentState = screenState.value
        if (currentState !is SettingsState.SettingsHome){
            _screenState.value = SettingsState.SettingsHome
        }
    }
}