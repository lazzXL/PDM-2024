package pt.isel.viewmodel

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Test
import pt.isel.channel_invitation.ChannelInvitationViewModel
import pt.isel.channel_invitation.ChannelInviteScreenState
import pt.isel.domain.Permission

@OptIn(ExperimentalCoroutinesApi::class)
class ChannelInviteViewModelTests {

    @Test
    fun loadNewInvitation_updatesStateToDisplaying() = runTest {
        val viewModel = ChannelInvitationViewModel(1u)
        viewModel.loadNewInvitation(Permission.READ_WRITE)?.join()
        val state = viewModel.screenState.value
        assert(state is ChannelInviteScreenState.Displaying) {
            "Expected state to be Displaying, but was $state"
        }
    }

    @Test
    fun resetErrorState_updatesStateToDisplaying() {
        val viewModel = ChannelInvitationViewModel(1u)
        viewModel.resetErrorState()
        val state = viewModel.screenState.value
        assert(state is ChannelInviteScreenState.Displaying) {
            "Expected state to be Displaying, but was $state"
        }
    }

    @Test
    fun initialState_isDisplaying() {
        val viewModel = ChannelInvitationViewModel(1u)
        val state = viewModel.screenState.value
        assert(state is ChannelInviteScreenState.Displaying) {
            "Expected state to be Displaying, but was $state"
        }
    }

    @Test
    fun loadNewInvitation_setsStateToLoading() = runTest {
        val viewModel = ChannelInvitationViewModel(1u)
        viewModel.loadNewInvitation(Permission.READ_WRITE)
        val state = viewModel.screenState.value
        assert(state is ChannelInviteScreenState.Loading) {
            "Expected state to be Loading, but was $state"
        }
    }
}