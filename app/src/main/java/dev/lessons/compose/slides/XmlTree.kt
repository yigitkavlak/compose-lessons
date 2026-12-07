package dev.lessons.compose.slides

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*
import android.view.LayoutInflater
import android.view.View
import android.widget.LinearLayout
import androidx.compose.ui.viewinterop.AndroidView
import dev.lessons.compose.R

@Composable
fun XmlTree() {
    var shown by remember { mutableStateOf(false) }
    var measurement by remember { mutableStateOf("Waiting for layout") }
    Column {
        Text("LinearLayout")
        Text("    ├ TextView  " + if (shown) "(visible)" else "(gone)")
        Text("    └ Button")
        // XML bir kez View nesnelerine dönüştürülür. GONE olan çocuk ağaçta kalır.
        AndroidView(factory = { context ->
            (LayoutInflater.from(context).inflate(R.layout.favorite, null) as LinearLayout).apply {
                findViewById<View>(R.id.toggle).setOnClickListener { shown = !shown }
            }
        }, update = { root ->
            root.findViewById<View>(R.id.star).visibility = if (shown) View.VISIBLE else View.GONE
            val button = root.findViewById<android.widget.Button>(R.id.toggle)
            button.text = if (shown) "Remove" else "Add"
            // Ölçüm boyutu, yerleşim konumu belirler. Ardından Android görünür çocukları çizer.
            button.addOnLayoutChangeListener(object : View.OnLayoutChangeListener {
                override fun onLayoutChange(v: View, l: Int, t: Int, r: Int, b: Int,
                    oldL: Int, oldT: Int, oldR: Int, oldB: Int) {
                    v.removeOnLayoutChangeListener(this)
                    measurement = "Button: ${v.measuredWidth} × ${v.measuredHeight} px at ($l, $t)"
                }
            })
        })
        Text(measurement)
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun XmlTreePreview() { MaterialTheme { XmlTree() } }
