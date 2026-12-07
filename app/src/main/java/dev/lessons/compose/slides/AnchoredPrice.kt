package dev.lessons.compose.slides

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import androidx.compose.ui.text.style.TextOverflow

@Composable
fun AnchoredPrice() {
    var long by remember { mutableStateOf(false) }
    Column {
        Button({ long = !long }) { Text("Change price width") }
        ConstraintLayout(Modifier.fillMaxWidth()) {
            val (title, price) = createRefs()
            Text(if (long) "€12,345.00" else "€12", Modifier.constrainAs(price) {
                top.linkTo(parent.top)
                end.linkTo(parent.end)
            })
            Text("Large unlined notebook for design sketches", Modifier.constrainAs(title) {
                start.linkTo(parent.start)
                end.linkTo(price.start, margin = 8.dp)
                top.linkTo(parent.top)
                // Başlık, iki bağlantı arasında kalan genişliği kullanır.
                width = Dimension.fillToConstraints
            }, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun AnchoredPricePreview() { MaterialTheme { AnchoredPrice() } }
