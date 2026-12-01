package dev.lessons.compose.state

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview

private data class Bookmark(val page: Int, val marked: Boolean)

private val bookmarkSaver = listSaver<Bookmark, Any>(
    save = { listOf(it.page, it.marked) },
    restore = { Bookmark(it[0] as Int, it[1] as Boolean) }
)

@Preview(showBackground = true)
@Composable
fun SavedBookmark() {
    // Android iki küçük değeri saklar. Saver geri yükleme sırasında Bookmark nesnesini kurar.
    var bookmark by rememberSaveable(stateSaver = bookmarkSaver) {
        mutableStateOf(Bookmark(1, false))
    }
    Column {
        Text("Page: ${bookmark.page}")
        Text(if (bookmark.marked) "Marked" else "Unmarked")
        Button(onClick = { bookmark = bookmark.copy(page = bookmark.page + 1) }) { Text("Next page") }
        Button(onClick = { bookmark = bookmark.copy(marked = !bookmark.marked) }) { Text("Toggle mark") }
    }
}
