package pt.isel.home.views

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pt.isel.domain.Channel
import pt.isel.R
import pt.isel.domain.Visibility
import pt.isel.ui.theme.BenficaRed
import pt.isel.ui.theme.LightRed
import pt.isel.ui.theme.TitleRed

const val PUBLIC_CHANNELS_VIEW_TEST_TAG = "PublicChannelsView"
const val CHANNEL_COLUMN_TEST_TAG = "ChannelColumn"
const val CHANNEL_CARD_TEST_TAG_PREFIX = "ChannelCard_"
const val CHANNEL_NAME_TEST_TAG_PREFIX = "ChannelName_"
const val CHANNEL_DESCRIPTION_TEST_TAG_PREFIX = "ChannelDescription_"

@Composable
fun PublicChannelAvailableView(
    joinChannel: (Channel) -> Unit,
    channels: List<Channel>,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize().testTag(PUBLIC_CHANNELS_VIEW_TEST_TAG)
    ) { innerPadding ->
        val halfChannelsSize = channels.size / 2
        Column(
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            Text(
                text = stringResource(R.string.publicChannelsAvailable),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = BenficaRed,
                modifier = Modifier.padding(8.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {
                ChannelColumn(
                    joinChannel,
                    channels = channels.subList(0, channels.size - halfChannelsSize),
                    modifier = Modifier.testTag(CHANNEL_COLUMN_TEST_TAG)
                )
                ChannelColumn(
                    joinChannel,
                    channels = channels.subList(halfChannelsSize, channels.size),
                    modifier = Modifier.testTag(CHANNEL_COLUMN_TEST_TAG)
                )
            }
        }
    }
}

@Composable
fun ChannelColumn(
    joinChannel: (Channel) -> Unit,
    channels: List<Channel>,
    modifier: Modifier = Modifier
) {
    Column(
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start,
        modifier = modifier
            .padding(8.dp)
    ) {
        channels.forEachIndexed { index, channel ->
            ChannelCard(
                joinChannel = joinChannel,
                channel = channel,
                index = index,
                modifier = Modifier.testTag(CHANNEL_CARD_TEST_TAG_PREFIX + index)
            )
        }
    }
}

@Composable
fun ChannelCard(
    joinChannel: (Channel) -> Unit,
    channel: Channel,
    index: Int,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = LightRed,
        shadowElevation = 8.dp,
        modifier = modifier
            .padding(8.dp)
            .height(120.dp)
            .fillMaxSize()
            .clickable {
                Toast.makeText(context, "Joining channel: ${channel.name}", Toast.LENGTH_SHORT).show()
                joinChannel(channel)
            }
    ) {
        Column(
            verticalArrangement = Arrangement.SpaceEvenly,
            horizontalAlignment = Alignment.Start,
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = channel.name,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                ),
                color = TitleRed,
                modifier = Modifier.testTag(CHANNEL_NAME_TEST_TAG_PREFIX + index)
            )
            Text(
                text = channel.description,
                style = MaterialTheme.typography.bodySmall.copy(fontSize = 14.sp),
                color = TitleRed,
                modifier = Modifier.testTag(CHANNEL_DESCRIPTION_TEST_TAG_PREFIX + index)
            )
        }
    }
}