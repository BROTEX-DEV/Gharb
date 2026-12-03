package dev.brotex.pixora

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Night = Color(0xFF101016)
private val Violet = Color(0xFF9B70FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PixoraApp() }
    }
}

private data class StrokeData(val points: List<Offset>, val color: Color, val width: Float)

@Composable
private fun PixoraApp() {
    var brushSize by remember { mutableFloatStateOf(8f) }
    var selectedColor by remember { mutableStateOf(Color(0xFF24202F)) }
    val strokes = remember { mutableStateListOf<StrokeData>() }
    var currentPoints by remember { mutableStateOf<List<Offset>>(emptyList()) }

    MaterialTheme(colorScheme = darkColorScheme(background = Night, primary = Violet)) {
        Column(
            Modifier.fillMaxSize().background(Night).padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text("PIXORA", color = Color.White, fontSize = 25.sp)
                    Text("Digital Art Studio • v0.1.0", color = Color.LightGray, fontSize = 11.sp)
                }
                Text("●", color = Violet, fontSize = 24.sp)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(Color(0xFF24202F), Color(0xFFE85D75), Color(0xFFFFC857), Color(0xFF58C4A7), Color.White)
                    .forEach { color ->
                        Surface(
                            onClick = { selectedColor = color },
                            shape = RoundedCornerShape(50),
                            color = color,
                            modifier = Modifier.size(30.dp),
                            border = if (selectedColor == color) BorderStroke(2.dp, Violet) else null
                        ) {}
                    }
                Spacer(Modifier.weight(1f))
                TextButton(onClick = { if (strokes.isNotEmpty()) strokes.removeAt(strokes.lastIndex) }) { Text("Undo") }
                TextButton(onClick = { strokes.clear(); currentPoints = emptyList() }) { Text("Clear") }
            }
            Text("Brush size: ${brushSize.toInt()}", color = Color.LightGray, fontSize = 12.sp)
            Slider(value = brushSize, onValueChange = { brushSize = it }, valueRange = 2f..36f)
            Canvas(
                Modifier.fillMaxWidth().weight(1f)
                    .background(Color(0xFFF7F5FA), RoundedCornerShape(18.dp))
                    .pointerInput(selectedColor, brushSize) {
                        detectDragGestures(
                            onDragStart = { start -> currentPoints = listOf(start) },
                            onDrag = { change, _ -> currentPoints = currentPoints + change.position },
                            onDragEnd = {
                                if (currentPoints.isNotEmpty()) strokes.add(StrokeData(currentPoints, selectedColor, brushSize))
                                currentPoints = emptyList()
                            }
                        )
                    }
            ) {
                fun drawStroke(points: List<Offset>, color: Color, width: Float) {
                    if (points.isEmpty()) return
                    val path = Path().apply {
                        moveTo(points.first().x, points.first().y)
                        points.drop(1).forEach { lineTo(it.x, it.y) }
                    }
                    drawPath(path, color, style = Stroke(width, cap = StrokeCap.Round))
                    if (points.size == 1) drawCircle(color, width / 2, points.first())
                }
                strokes.forEach { drawStroke(it.points, it.color, it.width) }
                drawStroke(currentPoints, selectedColor, brushSize)
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Layers", color = Color.White, fontSize = 14.sp)
                Text("1 layer • Background", color = Color.LightGray, fontSize = 12.sp)
            }
            Text("Starter workspace — layered .pix saving and advanced tools are planned next.",
                color = Color(0xFFAAA6B8), fontSize = 11.sp)
        }
    }
}
