package net.bobdb.endnotetool

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun TodoScreen(viewModel: TodoViewModel = viewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("What's Next?", style = MaterialTheme.typography.headlineLarge)
        Spacer(Modifier.height(32.dp))

        Button(
            onClick = { viewModel.fetchTodo() },
            enabled = state !is UiState.Loading
        ) {
            Text(if (state is UiState.Loading) "Loading..." else "Get My Next Todo")
        }

        Spacer(Modifier.height(32.dp))

        when (val s = state) {
            is UiState.Success -> Text(s.todo, style = MaterialTheme.typography.titleLarge)
            is UiState.Error   -> Text(s.message, color = MaterialTheme.colorScheme.error)
            else               -> {}
        }
    }
}
