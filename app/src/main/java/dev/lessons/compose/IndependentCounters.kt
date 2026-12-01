package dev.lessons.compose

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun IndependentCounters() {
    Column {
        LocalCounter("Upper")
        LocalCounter("Lower")
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun IndependentCountersPreview() {
    MaterialTheme { IndependentCounters() }
}

