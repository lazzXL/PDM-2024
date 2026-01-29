package pt.isel.viewmodel

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Test
import pt.isel.createChannel.CreateChannelScreenState
import pt.isel.createChannel.CreateChannelViewModel

@OptIn(ExperimentalCoroutinesApi::class)
class CreateChannelViewModelTest {

    @Test
    fun createNewChannel_updatesStateToDisplaying() = runTest {
        val viewModel = CreateChannelViewModel()
        viewModel.createNewChannel("Test Channel", "Description", true)?.join()
        val state = viewModel.screenState.value
        assert(state is CreateChannelScreenState.Displaying) {
            "Expected state to be Displaying, but was $state"
        }
    }

    @Test
    fun createNewChannel_updatesStateToError_onFailure() = runTest {
        val viewModel = CreateChannelViewModel()
        viewModel.createNewChannel("", "", true)?.join() // Assuming empty name/description causes failure
        val state = viewModel.screenState.value
        assert(state is CreateChannelScreenState.Error) {
            "Expected state to be Error, but was $state"
        }
    }

    @Test
    fun resetErrorState_updatesStateToDisplaying() {
        val viewModel = CreateChannelViewModel()
        viewModel.resetErrorState()
        val state = viewModel.screenState.value
        assert(state is CreateChannelScreenState.Displaying) {
            "Expected state to be Displaying, but was $state"
        }
    }

    @Test
    fun initialState_isDisplaying() {
        val viewModel = CreateChannelViewModel()
        val state = viewModel.screenState.value
        assert(state is CreateChannelScreenState.Displaying) {
            "Expected state to be Displaying, but was $state"
        }
    }

    @Test
    fun createNewChannel_setsStateToLoading() = runTest {
        val viewModel = CreateChannelViewModel()
        viewModel.createNewChannel("Test Channel", "Description", true)
        val state = viewModel.screenState.value
        assert(state is CreateChannelScreenState.Loading) {
            "Expected state to be Loading, but was $state"
        }
    }
}