package dev.lessons.compose.runtime

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Preview(showBackground = true)
@Composable
fun EventCoroutine() {
    val scope = rememberCoroutineScope()
    var job by remember { mutableStateOf<Job?>(null) }
    var status by remember { mutableStateOf("Ready") }
    Column {
        Text(status)
        Button(enabled = status != "Sending", onClick = {
            status = "Sending"
            // İş dokununca başlar. Bu çağrı ekrandan kaldırıldığında scope işi iptal eder.
            job = scope.launch {
                delay(2000)
                status = "Sent"
            }
        }) { Text("Send message") }
        Button(enabled = status == "Sending", onClick = {
            job?.cancel()
            status = "Cancelled"
        }) { Text("Cancel send") }
    }
}
