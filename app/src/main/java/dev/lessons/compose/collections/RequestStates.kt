package dev.lessons.compose.collections

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import kotlinx.coroutines.delay

private sealed interface RequestResult {
    data object Loading : RequestResult
    data object Failed : RequestResult
    data class Loaded(val topics: List<String>) : RequestResult
}

@Composable
fun RequestStates() {
    var attempt by remember { mutableIntStateOf(0) }
    var result by remember { mutableStateOf<RequestResult>(RequestResult.Loading) }
    LaunchedEffect(attempt) {
        // Deneme numarası değişince yeni istek başlar. Ekrandan ayrılınca bekleme iptal edilir.
        delay(800)
        result = if (attempt == 0) RequestResult.Failed
                 else RequestResult.Loaded(listOf("Layouts", "State"))
    }
    RequestContent(result) {
        result = RequestResult.Loading
        attempt++
    }
}

@Composable
private fun RequestContent(result: RequestResult, retry: () -> Unit) {
    Column {
        when (result) {
            RequestResult.Loading -> Text("Loading topics…")
            RequestResult.Failed -> {
                Text("Could not load topics")
                Button(onClick = retry) { Text("Retry") }
            }
            is RequestResult.Loaded -> result.topics.forEach { Text(it) }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun RequestStatesPreview() {
    MaterialTheme { RequestContent(RequestResult.Failed, retry = {}) }
}
