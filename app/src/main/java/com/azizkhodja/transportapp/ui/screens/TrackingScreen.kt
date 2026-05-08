package com.azizkhodja.transportapp.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.azizkhodja.transportapp.ui.theme.AccentSoft
import com.azizkhodja.transportapp.ui.theme.AccentYellow
import com.azizkhodja.transportapp.ui.theme.CardBlue
import com.azizkhodja.transportapp.ui.theme.DarkNavy
import com.azizkhodja.transportapp.ui.theme.TextMuted
import com.azizkhodja.transportapp.ui.theme.TextPrimary
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrackingScreen() {
    var step by remember { mutableIntStateOf(0) }
    val totalSteps = 10

    LaunchedEffect(Unit) {
        while (step < totalSteps) {
            delay(3000)
            step += 1
        }
    }

    val progress = step.toFloat() / totalSteps
    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = tween(800),
        label = "progress"
    )

    val minutesLeft = (totalSteps - step) * 3 / 10
    val arrivalText = if (step >= totalSteps) "Transport yetib keldi! 🎉"
    else "Transport ~${(minutesLeft + 1).coerceAtLeast(1)} daqiqada yetib keladi"

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Kuzatuv",
                        style = MaterialTheme.typography.headlineMedium,
                        color = TextPrimary
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DarkNavy)
            )
        },
        containerColor = DarkNavy
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(320.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = CardBlue)
            ) {
                Box(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                    CityMapCanvas(progress = animatedProgress)
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = CardBlue)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = arrivalText,
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(Modifier.height(12.dp))
                    LinearProgressIndicator(
                        progress = { animatedProgress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp),
                        color = AccentYellow,
                        trackColor = DarkNavy,
                        strokeCap = ProgressIndicatorDefaults.LinearStrokeCap
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "${(animatedProgress * 100).toInt()}% bosib o'tildi",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextMuted
                    )
                }
            }
        }
    }
}

@Composable
private fun CityMapCanvas(progress: Float) {
    val routeColor = AccentSoft
    val accentColor = AccentYellow
    val mutedColor = TextMuted

    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        // Background grid (faint roads)
        val gridStroke = 1.5f
        for (i in 1..4) {
            val y = h * i / 5f
            drawLine(
                color = mutedColor.copy(alpha = 0.2f),
                start = Offset(0f, y),
                end = Offset(w, y),
                strokeWidth = gridStroke
            )
        }
        for (i in 1..4) {
            val x = w * i / 5f
            drawLine(
                color = mutedColor.copy(alpha = 0.2f),
                start = Offset(x, 0f),
                end = Offset(x, h),
                strokeWidth = gridStroke
            )
        }

        // Route polyline (zigzag)
        val points = listOf(
            Offset(w * 0.05f, h * 0.85f),
            Offset(w * 0.25f, h * 0.85f),
            Offset(w * 0.25f, h * 0.55f),
            Offset(w * 0.55f, h * 0.55f),
            Offset(w * 0.55f, h * 0.25f),
            Offset(w * 0.95f, h * 0.25f)
        )

        for (i in 0 until points.size - 1) {
            drawLine(
                color = routeColor,
                start = points[i],
                end = points[i + 1],
                strokeWidth = 8f
            )
        }

        // Stops (circles)
        points.forEachIndexed { idx, p ->
            drawCircle(
                color = if (idx == 0 || idx == points.size - 1) accentColor else routeColor,
                radius = 12f,
                center = p
            )
            drawCircle(
                color = if (idx == 0 || idx == points.size - 1) DarkNavy else CardBlue,
                radius = 6f,
                center = p
            )
        }

        // Vehicle position along the polyline
        val vehiclePos = positionAlongPath(points, progress.coerceIn(0f, 1f))
        drawCircle(
            color = accentColor,
            radius = 22f,
            center = vehiclePos,
            style = Stroke(width = 3f)
        )
        drawCircle(
            color = accentColor,
            radius = 14f,
            center = vehiclePos
        )
    }
}

private fun positionAlongPath(points: List<Offset>, t: Float): Offset {
    if (points.size < 2) return points.firstOrNull() ?: Offset.Zero
    val segments = points.zipWithNext()
    val lengths = segments.map { (a, b) -> distance(a, b) }
    val total = lengths.sum()
    if (total == 0f) return points.first()
    val target = t * total
    var acc = 0f
    for ((i, len) in lengths.withIndex()) {
        if (acc + len >= target) {
            val (a, b) = segments[i]
            val local = if (len == 0f) 0f else (target - acc) / len
            return Offset(
                a.x + (b.x - a.x) * local,
                a.y + (b.y - a.y) * local
            )
        }
        acc += len
    }
    return points.last()
}

private fun distance(a: Offset, b: Offset): Float {
    val dx = b.x - a.x
    val dy = b.y - a.y
    return kotlin.math.sqrt(dx * dx + dy * dy)
}
