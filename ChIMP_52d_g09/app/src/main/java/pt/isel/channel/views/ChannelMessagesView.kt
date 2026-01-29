package pt.isel.channel.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pt.isel.channel.ChannelScreenState
import pt.isel.domain.Channel
import pt.isel.domain.Email
import pt.isel.domain.Message
import pt.isel.domain.Participant
import pt.isel.domain.Permission
import pt.isel.domain.User
import pt.isel.domain.Visibility
import pt.isel.ui.theme.LightGray
import java.time.LocalDateTime

const val CHANNEL_COLUMN_TEST_TAG = "channel_column"

data class ScrollInfo(
    val index: Int = 0,
    val offset: Int = 0
)

@Composable
fun ChannelMessagesView(
    state: ChannelScreenState.DisplayMessages,
    onGetChannelDetailsIntent: (LazyListState) -> Unit,
    onMessageChangeIntent: (String) -> Unit,
    onSendMessageIntent: () -> Unit,
    onReturnIntent: () -> Unit,
    onLoadMoreMessagesIntent: (LazyListState) -> Unit,
    sendMessageButtonEnabled: Boolean = true,
    modifier: Modifier = Modifier
){

    val leftParticipant = Participant(
        0u,
        User( 0u , "User not found" , Email("usernotfound@email.com") ),
        Channel(1u, "Channel 1", "Channel 1 description", 1u, Visibility.PUBLIC),
        Permission.READ_WRITE
    )
    val writePermission = state.participants.first { it.user.id == state.user.id }.permission == Permission.READ_WRITE


    val listState = rememberLazyListState(
        initialFirstVisibleItemIndex = state.scrollInfo.index,
        initialFirstVisibleItemScrollOffset = state.scrollInfo.offset,
    )

    Scaffold(
        modifier = modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(LightGray)
                .testTag(CHANNEL_COLUMN_TEST_TAG)
            ,
        ) {
            ChannelTopBarView(
                state.channel.name,
                onReturnIntent,
            ) { onGetChannelDetailsIntent(listState) }

            HorizontalDivider(thickness = 1.dp, color = Color.LightGray)

            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                reverseLayout = true
            ) {
                items(state.messages.size) { index ->
                    val message = state.messages[index]
                    val participant = state.participants.firstOrNull{ it.id == message.senderId } ?: leftParticipant
                    MessageBubble(message, participant, participant.user.id == state.user.id)
                }
                if (state.moreUnloadedMessagesExist) {
                    item {
                        Button(
                            onClick = {onLoadMoreMessagesIntent(listState)},
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(8.dp)
                        ) {
                            Text(text = "Load More Messages")
                        }
                    }
                }
            }

            HorizontalDivider(thickness = 1.dp, color = Color.LightGray)

            if(writePermission){
                ChannelTextBoxView(
                    state.currentMessage,
                    onSendMessageIntent,
                    onMessageChangeIntent,
                    sendMessageButtonEnabled
                )
            }
        }

    }

}
