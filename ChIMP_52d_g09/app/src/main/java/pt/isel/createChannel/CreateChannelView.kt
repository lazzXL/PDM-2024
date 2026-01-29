package pt.isel.createChannel

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import pt.isel.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateChannelView(
    prevName: String?,
    prevDescription: String?,
    prevIsPublic: Boolean,
    buttonEnabled: Boolean = true,
    onReturn: () -> Unit,
    createChannel: (String, String, Boolean) -> Unit
) {
    var name by remember { mutableStateOf(TextFieldValue(prevName ?: "")) }
    var description by remember { mutableStateOf(TextFieldValue(prevDescription ?: "")) }
    var isPublic by remember { mutableStateOf(prevIsPublic) }

    TopAppBar(
        title = { Text(text = stringResource(R.string.create_channel_title)) },
        navigationIcon = {
            IconButton(onClick = onReturn) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Go back")
            }
        }
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text(stringResource(R.string.channel_name_label)) },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text(stringResource(R.string.channel_description_label)) },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.channel_public_label))
            Switch(
                checked = isPublic,
                onCheckedChange = { isPublic = it }
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { createChannel(name.text, description.text, isPublic) },
            enabled = buttonEnabled,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.create_channel_button_text))
        }
    }
}
