package dev.lessons.compose.foundations

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.foundation.layout.Column
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.viewinterop.AndroidView
import dev.lessons.compose.R

@Composable
fun XmlFavorite() {
    var skip by remember { mutableStateOf(false) }
    Column {
        OutlinedButton({ skip = !skip }) { Text("Skip star update: $skip") }
        AndroidView(factory = { context ->
            // inflate, XML etiketlerine karşılık gelen View nesnelerini oluşturur.
            val root = android.widget.FrameLayout(context)
            android.view.LayoutInflater.from(context).inflate(R.layout.favorite, root, true)
            val star = root.findViewById<android.widget.TextView>(R.id.star)
            val button = root.findViewById<android.widget.Button>(R.id.toggle)
            var favorite = false
            button.setOnClickListener {
                favorite = !favorite
                // Düğmeye dokununca dinleyici hem yıldızın görünürlüğünü hem de düğme metnini değiştirir.
                if (!skip) star.visibility = if (favorite) android.view.View.VISIBLE else android.view.View.GONE
                button.text = if (favorite) "Remove favorite" else "Add favorite"
            }
            root
        })
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun XmlFavoritePreview() {
    MaterialTheme { XmlFavorite() }
}

