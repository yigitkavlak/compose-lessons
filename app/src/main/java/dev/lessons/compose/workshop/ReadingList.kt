package dev.lessons.compose.workshop

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ReadingListViewModel : ViewModel() {
    private val completed = MutableStateFlow<Set<String>>(emptySet())
    val completedTopics = completed.asStateFlow()

    fun toggle(topic: String) {
        // Yeni küme yayımlandığında liste ve ayrıntı ekranı aynı güncel bilgiyi görür.
        completed.update { if (topic in it) it - topic else it + topic }
    }
}

@Composable
fun ReadingList() {
    val model: ReadingListViewModel = viewModel()
    // Ekran etkinken değişiklikler izlenir. Liste ve ayrıntı ekranı aynı veriyi kullanır.
    val completed by model.completedTopics.collectAsStateWithLifecycle()
    var selected by rememberSaveable { mutableStateOf<String?>(null) }
    val topic = selected
    BackHandler(enabled = topic != null) { selected = null }
    if (topic == null) {
        Column {
            Text("Completed: ${completed.size} / 2")
            listOf("Layouts", "State").forEach { name ->
                TextButton(onClick = { selected = name }) { Text(name) }
            }
        }
    } else {
        ReadingDetail(topic, topic in completed, { model.toggle(topic) }, { selected = null })
    }
}

@Composable
private fun ReadingDetail(topic: String, completed: Boolean, toggle: () -> Unit, back: () -> Unit) {
    Column {
        Text("Topic: $topic")
        Button(onClick = toggle) { Text(if (completed) "Mark unread" else "Mark complete") }
        TextButton(onClick = back) { Text("Back to topics") }
    }
}

@Preview(showBackground = true)
@Composable
private fun ReadingDetailPreview() {
    MaterialTheme { ReadingDetail("Layouts", false, {}, {}) }
}
