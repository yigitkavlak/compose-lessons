package dev.lessons.compose

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.key
import androidx.compose.runtime.DisposableEffect
import androidx.core.util.Consumer
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val initialCode = intent.data?.lastPathSegment
        setContent {
            MaterialTheme {
                var code by rememberSaveable { mutableStateOf(initialCode) }
                DisposableEffect(Unit) {
                    // Activity zaten açıksa yeni ders bağlantısı, ekranda gösterilen dersi değiştirir.
                    val listener = Consumer<Intent> { incoming ->
                        if (incoming.action == Intent.ACTION_VIEW) {
                            setIntent(incoming)
                            code = incoming.data?.lastPathSegment
                        }
                    }
                    addOnNewIntentListener(listener)
                    onDispose { removeOnNewIntentListener(listener) }
                }
                val lesson = lessons.find { it.code == code }
                BackHandler(lesson != null) { code = null }
                Surface(Modifier.fillMaxSize()) {
                    Column(Modifier.safeDrawingPadding().imePadding().padding(16.dp)) {
                        if (lesson == null) {
                            Text("Compose Lessons", style = MaterialTheme.typography.headlineMedium)
                            Text("Start with 00. Edit the example, run it and check your prediction.")
                            LazyColumn {
                                items(lessons) { item ->
                                    TextButton(onClick = { code = item.code }) {
                                        Text("${item.code}   ${item.title}")
                                    }
                                }
                            }
                        } else {
                            TextButton(onClick = { code = null }) { Text("‹ All lessons") }
                            key(lesson.code) {
                                Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                    Text("${lesson.code} · ${lesson.title}", style = MaterialTheme.typography.headlineSmall)
                                    Text(lesson.explanation)
                                    Text(lesson.exercise, color = MaterialTheme.colorScheme.primary)
                                    HorizontalDivider()
                                    lesson.example()
                                    val checkpoint = checkpoints.getValue(lesson.code)
                                    var showAnswer by rememberSaveable(lesson.code) { mutableStateOf(false) }
                                    HorizontalDivider()
                                    Text(checkpoint.question, style = MaterialTheme.typography.titleMedium)
                                    TextButton(onClick = { showAnswer = !showAnswer }) {
                                        Text(if (showAnswer) "Hide explanation" else "Check your prediction")
                                    }
                                    if (showAnswer) Text(checkpoint.answer)
                                    val next = lessons.getOrNull(lessons.indexOf(lesson) + 1)
                                    if (next != null) {
                                        TextButton(onClick = { code = next.code }) {
                                            Text("Next · ${next.code} · ${next.title}")
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

