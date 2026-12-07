package dev.lessons.compose

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.core.util.Consumer
import dev.lessons.compose.workshop.CatalogWorkshop

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // İlk kompozisyon burada başlar. Ders değiştiğinde aynı içerik güncellenir.
        setContent {
            MaterialTheme { CourseScreen(this) }
        }
    }
}

private fun Intent.lessonCode() = data?.takeIf {
    it.scheme == "composelessons" && it.host == "lesson"
}?.lastPathSegment

private fun Intent.fullRoute() = data?.takeIf { it.isHierarchical }?.getQueryParameter("route") == "all" ||
    course.any { it.id == lessonCode() && it.extra }

@Composable
private fun CourseScreen(activity: MainActivity) {
    var code by rememberSaveable { mutableStateOf(activity.intent.lessonCode()) }
    var full by rememberSaveable { mutableStateOf(activity.intent.fullRoute()) }
    var revision by rememberSaveable { mutableIntStateOf(0) }
    DisposableEffect(activity) {
        // Açık uygulamaya yeni bağlantı gelirse aynı ders bile baştan çalışır.
        val listener = Consumer<Intent> { incoming ->
            code = incoming.lessonCode()
            full = incoming.fullRoute()
            revision++
        }
        activity.addOnNewIntentListener(listener)
        onDispose { activity.removeOnNewIntentListener(listener) }
    }
    val route = if (full) course else course.filterNot { it.extra }
    val current = route.find { it.id == code }
    val lesson = current?.lesson ?: lessons.find { it.code == code }
    BackHandler(lesson != null) { code = null }
    Surface(Modifier.fillMaxSize()) {
        Column(Modifier.safeDrawingPadding().imePadding().padding(horizontal = 16.dp)) {
            if (lesson == null) {
                Text("Compose Lessons", style = MaterialTheme.typography.headlineMedium)
                Row {
                    FilterChip(!full, { full = false }, { Text("Essentials") })
                    Spacer(Modifier.width(12.dp))
                    FilterChip(full, { full = true }, { Text("All slides") })
                }
                LazyColumn {
                    route.forEachIndexed { i, step ->
                        if (i == 0 || route[i - 1].section != step.section) {
                            item { Text(step.section, style = MaterialTheme.typography.titleMedium) }
                        }
                        item(key = step.id) {
                            TextButton({ code = step.id }) { Text("${i + 3}. ${step.title}") }
                        }
                    }
                    item { Text("Extra practice", style = MaterialTheme.typography.titleMedium) }
                    items(extras, key = { it.code }) { item ->
                        TextButton({ code = item.code }) { Text("${item.code} · ${item.title}") }
                    }
                }
            } else {
                val index = route.indexOf(current)
                val sequence = if (current == null) extras else route.map { it.lesson }
                val position = sequence.indexOf(lesson)
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    TextButton({ code = null }) { Text("Lessons") }
                    TextButton({ revision++ }) { Text("Reset") }
                    TextButton({ code = sequence[position - 1].code }, enabled = position > 0) { Text("Previous") }
                    TextButton({ code = sequence[position + 1].code }, enabled = position in 0 until sequence.lastIndex) { Text("Next") }
                }
                // Yeni dersin yerel durumu ve kaydırma konumu önceki dersten bağımsızdır.
                key(lesson.code, revision) {
                    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        if (current != null) {
                            Text("Slide ${index + 3} / ${route.size + 2} · ${if (full) "All slides" else "Essentials"}")
                        }
                        Text(current?.title ?: lesson.title, style = MaterialTheme.typography.headlineSmall)
                        Text(current?.file ?: lesson.code, style = MaterialTheme.typography.labelLarge)
                        Text(lesson.exercise, color = MaterialTheme.colorScheme.primary)
                        HorizontalDivider()
                        if (lesson.code == "09p") {
                            var solution by rememberSaveable { mutableStateOf(false) }
                            OutlinedButton({ solution = !solution }) {
                                Text(if (solution) "Show starter" else "Run reference solution")
                            }
                            if (solution) CatalogWorkshop() else lesson.example()
                        } else lesson.example()
                        HorizontalDivider()
                        Text(lesson.explanation)
                        val check = current?.check ?: checkpoints.getValue(lesson.code)
                        var answer by rememberSaveable { mutableStateOf(false) }
                        Text(check.question, style = MaterialTheme.typography.titleMedium)
                        TextButton({ answer = !answer }) { Text(if (answer) "Hide answer" else "Show answer") }
                        if (answer) Text(check.answer)
                        Spacer(Modifier.height(20.dp))
                    }
                }
            }
        }
    }
}
