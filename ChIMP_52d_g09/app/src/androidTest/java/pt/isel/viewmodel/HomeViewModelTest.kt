package pt.isel.viewmodel

import org.junit.Test
import pt.isel.home.HomeScreenState
import pt.isel.home.HomeViewModel
import pt.isel.http.FakeApiAccess
import pt.isel.utils.MockUserInfoRepo
import pt.isel.utils.mockUserInfo

class HomeViewModelTest {
    private val mockUserInfo = mockUserInfo()
    private val mockRepo = MockUserInfoRepo(mockUserInfo)
    private val mockChimpServices = FakeApiAccess()
    private val sut = HomeViewModel(mockChimpServices, mockRepo)


    @Test
    fun initial_state_is_initialized(){
        val state = sut.screenState.value
        assert(state is HomeScreenState.Initialized) {
            "Expected state to be Initialized, but was $state"
        }
    }

    @Test
    fun change_to_settings_state(){
        sut.getSettingsState()
        val state = sut.screenState.value
        assert(state is HomeScreenState.Settings) {
            "Expected state to be Settings, but was $state"
        }
    }


}