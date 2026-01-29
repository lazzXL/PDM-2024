package pt.isel.viewmodel

import org.junit.Test
import pt.isel.home.settings.SettingsState
import pt.isel.home.settings.SettingsViewModel

class SettingsViewModelTests {

    @Test
    fun initial_state_is_SettingsHome(){
        val sut = SettingsViewModel()

        val state = sut.screenState.value
        assert(state is SettingsState.SettingsHome) {
            "Expected state to be SettingsHome, but was $state"
        }

    }

    @Test
    fun change_to_AboutAuthors_state(){
        val sut = SettingsViewModel()

        sut.getAboutAuthorsPage()
        val state = sut.screenState.value
        assert(state is SettingsState.AboutAuthors) {
            "Expected state to be AboutAuthors, but was $state"
        }
    }

    @Test
    fun return_to_settingsHome_from_other_states(){
        val sut = SettingsViewModel()

        sut.getAboutAuthorsPage()
        assert(sut.screenState.value is SettingsState.AboutAuthors) {
            "Expected state to be AboutAuthors, but was ${sut.screenState.value}"
        }

        sut.returnToSettingsHome()
        assert(sut.screenState.value is SettingsState.SettingsHome) {
            "Expected state to be SettingsHome, but was ${sut.screenState.value}"
        }

        sut.returnToSettingsHome()
        assert(sut.screenState.value is SettingsState.SettingsHome) {
            "Expected state to be SettingsHome, but was ${sut.screenState.value}"
        }
    }

    @Test
    fun stay_in_SettingsHome_when_already_in_SettingsHome() {
        val sut = SettingsViewModel()

        sut.returnToSettingsHome()
        val state = sut.screenState.value
        assert(state is SettingsState.SettingsHome) {
            "Expected state to be SettingsHome, but was $state"
        }
    }

    @Test
    fun stay_in_AboutAuthors_when_already_in_AboutAuthors() {
        val sut = SettingsViewModel()

        sut.getAboutAuthorsPage()
        sut.getAboutAuthorsPage()
        val state = sut.screenState.value
        assert(state is SettingsState.AboutAuthors) {
            "Expected state to be AboutAuthors, but was $state"
        }
    }



}