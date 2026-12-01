package dev.lessons.compose.foundations

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Preview(showBackground = true)
@Composable
fun NoticePractice() {
    // İki başlık aynı Column içinde. Her başlık ve içeriği için kullanabileceğin bir kart tanımla.
    Column {
        Text("Pickup")
        Text("Desk 4")
        Text("Delivery")
        Text("Friday")
    }
}
