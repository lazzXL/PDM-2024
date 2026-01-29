package pt.isel.home.views

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pt.isel.domain.Channel
import pt.isel.R
import java.util.UUID

const val CHANNEL_LIST_VIEW_TEST_TAG = "ChannelListView"
const val JOIN_BUTTON_TEST_TAG = "JoinButton"
const val CREATE_BUTTON_TEST_TAG = "CreateButton"
const val TEXT_FIELD_TEST_TAG = "TextField"
const val SUBMIT_BUTTON_TEST_TAG = "SubmitButton"
const val CHANNEL_ITEM_TEST_TAG = "ChannelItem"

@Composable
fun ChannelListView(
    joinPrivateChannel: (UUID) -> Unit,
    channels: List<Channel>,
    changeScreen: (Channel) -> Unit,
    createChannel: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showTextBox by remember { mutableStateOf(false) }
    var inputText by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .testTag(CHANNEL_LIST_VIEW_TEST_TAG),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.channelListTitle),
                fontSize = 30.sp,
                color = Color.Red
            )
            Spacer(modifier = Modifier.weight(1f))
            Button(
                onClick = { showTextBox = !showTextBox },
                modifier = Modifier.testTag(JOIN_BUTTON_TEST_TAG)
            ) {
                Text(text = "Join")
            }
            Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = createChannel,
                modifier = Modifier.testTag(CREATE_BUTTON_TEST_TAG)
            ) {
                Text(text = "Create")
            }
        }

        if (showTextBox) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                TextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    label = { Text("Code") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag(TEXT_FIELD_TEST_TAG)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = {
                        joinPrivateChannel(UUID.fromString(inputText))
                        inputText = ""
                    },
                    modifier = Modifier.testTag(SUBMIT_BUTTON_TEST_TAG)
                ) {
                    Text(text = "Submit")
                }
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(channels) { channel ->
                Column(
                    modifier = Modifier.testTag(CHANNEL_ITEM_TEST_TAG)
                ) {
                    Row(
                        modifier = Modifier
                            .padding(8.dp)
                            .clickable(onClick = { changeScreen(channel) }),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(
                            verticalArrangement = Arrangement.SpaceEvenly,
                            horizontalAlignment = Alignment.Start
                        ) {
                            Text(text = channel.name, fontSize = 20.sp, color = Color.Red)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = channel.description, fontSize = 16.sp, color = Color.Gray)
                        }
                    }
                    HorizontalDivider(thickness = 1.dp, color = Color.LightGray)
                }
            }
        }
    }
}