package pt.isel.viewmodel

import androidx.compose.foundation.lazy.LazyListState
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.test.runTest
import org.junit.Test
import pt.isel.channel.ChannelScreenState
import pt.isel.channel.ChannelViewModel
import pt.isel.domain.Channel
import pt.isel.http.FakeApiAccess
import pt.isel.domain.Visibility
import pt.isel.utils.MockUserInfoRepo
import pt.isel.utils.mockUserInfo

@OptIn(ExperimentalCoroutinesApi::class)
class ChannelViewModelTests {

    private val testChannel = Channel(1u, "Test Channel", "Description", 1u, Visibility.PUBLIC)
    private val testUserInfoRepo = MockUserInfoRepo(mockUserInfo())
    private val testService = FakeApiAccess()

    @Test
    fun loadData_updatesStateToDisplaying() = runTest {
        val viewModel = ChannelViewModel(testService, testUserInfoRepo, testChannel)
        viewModel.loadData()?.join()
        val state = viewModel.screenState.value
        assert(state is ChannelScreenState.DisplayMessages) {
            "Expected state to be DisplayMessages, but was $state"
        }
    }


    @Test
    fun returnToChannelMessages_updatesStateToDisplayMessages() = runTest {
        val viewModel = ChannelViewModel(testService, testUserInfoRepo, testChannel)
        viewModel.loadData()
        val lazyListState = LazyListState()
        viewModel.getChannelDetails(lazyListState)
        viewModel.returnToChannelMessages()
        delay(1000)
        val state = viewModel.screenState.value
        assert(state is ChannelScreenState.DisplayMessages) {
            "Expected state to be DisplayMessages, but was $state"
        }
    }

    @Test
    fun sendMessage_updatesStateToDisplayMessages_withNewMessage() = runTest {
        val viewModel = ChannelViewModel(testService, testUserInfoRepo, testChannel)
        viewModel.loadData()?.join()
        viewModel.updateMessageInput("New Message")
        viewModel.sendMessage()?.join()
        val state = viewModel.screenState.value
        val firstMessage = (state as ChannelScreenState.DisplayMessages).messages.first()
        assert(firstMessage.content == "New Message") {
            "Expected first message content to be 'New Message', but was $firstMessage"
        }
    }

    @Test
    fun loadMoreMessages_updatesStateWithMoreMessages() = runTest {
        val viewModel = ChannelViewModel(testService, testUserInfoRepo, testChannel)
        viewModel.loadData()?.join()
        val initialMessagesCount = (viewModel.screenState.value as ChannelScreenState.DisplayMessages).messages.size
        val lazyListState = LazyListState()
        viewModel.loadMoreMessages(lazyListState)?.join()
        val state = viewModel.screenState.value
        assert(state is ChannelScreenState.DisplayMessages && state.messages.size > initialMessagesCount) {
            "Expected more messages to be loaded, but message count did not increase"
        }
    }


    @Test
    fun initialState_isInitialized() {
        val viewModel = ChannelViewModel(testService, testUserInfoRepo, testChannel)
        val state = viewModel.screenState.value
        assert(state is ChannelScreenState.Initialized) {
            "Expected state to be Initialized, but was $state"
        }
    }
}