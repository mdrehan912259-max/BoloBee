package com.example.ui.components

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

internal fun DrawScope.drawHindiExtraIllustration(key: String, accentColor: Color) {
    val cx = size.width / 2f
    val cy = size.height / 2f
    val r = minOf(size.width, size.height) * 0.33f

    when (key) {
        "pomegranate" -> {
            drawCircle(Color(0xFFE53935), r, Offset(cx, cy + r * 0.1f))
            val crown = Path().apply {
                moveTo(cx - r * 0.3f, cy - r * 0.8f)
                lineTo(cx - r * 0.4f, cy - r * 1.15f)
                lineTo(cx, cy - r * 0.95f)
                lineTo(cx + r * 0.4f, cy - r * 1.15f)
                lineTo(cx + r * 0.3f, cy - r * 0.8f)
                close()
            }
            drawPath(crown, Color(0xFFC62828))
            drawCircle(Color(0xFFFFCDD2), r * 0.12f, Offset(cx - r * 0.3f, cy + r * 0.1f))
            drawCircle(Color(0xFFFFCDD2), r * 0.12f, Offset(cx + r * 0.25f, cy + r * 0.25f))
        }
        "tamarind" -> {
            drawOval(Color(0xFF795548), Offset(cx - r, cy - r * 0.35f), Size(r * 2f, r * 0.7f))
            drawCircle(Color(0xFF5D4037), r * 0.38f, Offset(cx - r * 0.45f, cy))
            drawCircle(Color(0xFF5D4037), r * 0.38f, Offset(cx + r * 0.45f, cy))
        }
        "sugarcane" -> {
            drawLine(Color(0xFF66BB6A), Offset(cx - r * 0.4f, cy + r), Offset(cx + r * 0.4f, cy - r), strokeWidth = r * 0.35f, cap = StrokeCap.Round)
            drawLine(Color(0xFF2E7D32), Offset(cx - r * 0.2f, cy + r * 0.2f), Offset(cx + r * 0.1f, cy + r * 0.4f), strokeWidth = 6f)
            drawLine(Color(0xFF2E7D32), Offset(cx + r * 0.05f, cy - r * 0.4f), Offset(cx + r * 0.35f, cy - r * 0.2f), strokeWidth = 6f)
        }
        "owl" -> {
            drawOval(Color(0xFF8D6E63), Offset(cx - r * 0.8f, cy - r * 0.85f), Size(r * 1.6f, r * 1.75f))
            drawCircle(Color.White, r * 0.34f, Offset(cx - r * 0.35f, cy - r * 0.25f))
            drawCircle(Color.White, r * 0.34f, Offset(cx + r * 0.35f, cy - r * 0.25f))
            drawCircle(Color(0xFF2D2218), r * 0.16f, Offset(cx - r * 0.35f, cy - r * 0.25f))
            drawCircle(Color(0xFF2D2218), r * 0.16f, Offset(cx + r * 0.35f, cy - r * 0.25f))
            drawCircle(Color(0xFFFFB300), r * 0.14f, Offset(cx, cy + r * 0.05f))
        }
        "wool" -> {
            drawCircle(Color(0xFFF15BB5), r * 0.95f, Offset(cx, cy))
            drawArc(Color.White.copy(alpha = 0.7f), 20f, 120f, false, Offset(cx - r * 0.7f, cy - r * 0.7f), Size(r * 1.4f, r * 1.4f), style = Stroke(width = 7f))
            drawArc(Color.White.copy(alpha = 0.7f), 190f, 120f, false, Offset(cx - r * 0.5f, cy - r * 0.5f), Size(r, r), style = Stroke(width = 7f))
        }
        "glasses" -> {
            drawCircle(Color(0xFF2EC4B6), r * 0.52f, Offset(cx - r * 0.62f, cy), style = Stroke(width = 10f))
            drawCircle(Color(0xFF2EC4B6), r * 0.52f, Offset(cx + r * 0.62f, cy), style = Stroke(width = 10f))
            drawLine(Color(0xFF2EC4B6), Offset(cx - r * 0.1f, cy), Offset(cx + r * 0.1f, cy), strokeWidth = 10f)
        }
        "flowerpot" -> {
            val pot = Path().apply {
                moveTo(cx - r * 0.65f, cy + r * 0.1f)
                lineTo(cx + r * 0.65f, cy + r * 0.1f)
                lineTo(cx + r * 0.45f, cy + r * 1.0f)
                lineTo(cx - r * 0.45f, cy + r * 1.0f)
                close()
            }
            drawPath(pot, Color(0xFFFF7043))
            drawLine(Color(0xFF43A047), Offset(cx, cy + r * 0.1f), Offset(cx, cy - r * 0.5f), strokeWidth = 8f)
            drawCircle(Color(0xFFF06292), r * 0.35f, Offset(cx, cy - r * 0.65f))
            drawCircle(Color(0xFFFFCA28), r * 0.16f, Offset(cx, cy - r * 0.65f))
        }
        "spoon" -> {
            drawOval(Color(0xFF90A4AE), Offset(cx - r * 0.35f, cy - r * 1.05f), Size(r * 0.7f, r * 0.9f))
            drawLine(Color(0xFF78909C), Offset(cx, cy - r * 0.2f), Offset(cx, cy + r * 1.05f), strokeWidth = r * 0.2f, cap = StrokeCap.Round)
        }
        "ship" -> {
            val hull = Path().apply {
                moveTo(cx - r, cy + r * 0.15f)
                lineTo(cx + r, cy + r * 0.15f)
                lineTo(cx + r * 0.7f, cy + r * 0.85f)
                lineTo(cx - r * 0.7f, cy + r * 0.85f)
                close()
            }
            drawPath(hull, Color(0xFF5B8DEF))
            val sail = Path().apply {
                moveTo(cx, cy - r * 0.95f)
                lineTo(cx + r * 0.75f, cy + r * 0.1f)
                lineTo(cx, cy + r * 0.1f)
                close()
            }
            drawPath(sail, Color(0xFFFFCA28))
        }
        "flag" -> {
            drawLine(Color(0xFF5D4037), Offset(cx - r * 0.65f, cy - r), Offset(cx - r * 0.65f, cy + r), strokeWidth = 10f, cap = StrokeCap.Round)
            drawRect(Color(0xFFFF9933), Offset(cx - r * 0.6f, cy - r * 0.95f), Size(r * 1.4f, r * 0.35f))
            drawRect(Color.White, Offset(cx - r * 0.6f, cy - r * 0.6f), Size(r * 1.4f, r * 0.35f))
            drawRect(Color(0xFF138808), Offset(cx - r * 0.6f, cy - r * 0.25f), Size(r * 1.4f, r * 0.35f))
            drawCircle(Color(0xFF000080), r * 0.14f, Offset(cx + r * 0.1f, cy - r * 0.42f), style = Stroke(width = 4f))
        }
        "tomato" -> {
            drawCircle(Color(0xFFE53935), r, Offset(cx, cy + r * 0.08f))
            drawCircle(Color(0xFF43A047), r * 0.22f, Offset(cx, cy - r * 0.85f))
        }
        "damaru", "dholak" -> {
            drawRoundRect(Color(0xFFFF7043), Offset(cx - r * 0.9f, cy - r * 0.55f), Size(r * 1.8f, r * 1.1f), CornerRadius(32f, 32f))
            drawOval(Color(0xFFFFF8E1), Offset(cx - r * 1.0f, cy - r * 0.55f), Size(r * 0.4f, r * 1.1f))
            drawOval(Color(0xFFFFF8E1), Offset(cx + r * 0.6f, cy - r * 0.55f), Size(r * 0.4f, r * 1.1f))
        }
        "watermelon" -> {
            drawArc(Color(0xFF43A047), 0f, 180f, true, Offset(cx - r, cy - r * 0.65f), Size(r * 2f, r * 1.6f))
            drawArc(Color(0xFFFF5252), 0f, 180f, true, Offset(cx - r * 0.85f, cy - r * 0.5f), Size(r * 1.7f, r * 1.3f))
            drawCircle(Color(0xFF2D2218), r * 0.07f, Offset(cx - r * 0.3f, cy + r * 0.3f))
            drawCircle(Color(0xFF2D2218), r * 0.07f, Offset(cx + r * 0.3f, cy + r * 0.3f))
        }
        "duck" -> {
            drawOval(Color(0xFFFFCA28), Offset(cx - r * 0.8f, cy - r * 0.1f), Size(r * 1.5f, r * 0.95f))
            drawCircle(Color(0xFFFFCA28), r * 0.48f, Offset(cx + r * 0.45f, cy - r * 0.45f))
            drawOval(Color(0xFFFF7043), Offset(cx + r * 0.78f, cy - r * 0.48f), Size(r * 0.45f, r * 0.25f))
            drawCircle(Color(0xFF2D2218), r * 0.09f, Offset(cx + r * 0.55f, cy - r * 0.55f))
        }
        "bear" -> {
            drawCircle(Color(0xFF6D4C41), r * 0.36f, Offset(cx - r * 0.7f, cy - r * 0.7f))
            drawCircle(Color(0xFF6D4C41), r * 0.36f, Offset(cx + r * 0.7f, cy - r * 0.7f))
            drawCircle(Color(0xFF8D6E63), r, Offset(cx, cy))
            drawCircle(Color(0xFF2D2218), r * 0.1f, Offset(cx - r * 0.35f, cy - r * 0.12f))
            drawCircle(Color(0xFF2D2218), r * 0.1f, Offset(cx + r * 0.35f, cy - r * 0.12f))
            drawCircle(Color(0xFF2D2218), r * 0.16f, Offset(cx, cy + r * 0.18f))
        }
        "hexagon" -> {
            val path = Path()
            for (i in 0 until 6) {
                val a = i * (Math.PI / 3.0)
                val x = cx + (r * kotlin.math.cos(a)).toFloat()
                val y = cy + (r * kotlin.math.sin(a)).toFloat()
                if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
            }
            path.close()
            drawPath(path, accentColor)
            drawPath(path, Color(0xFF2D2218), style = Stroke(width = 6f))
        }
        "book" -> {
            drawRoundRect(Color(0xFF5B8DEF), Offset(cx - r * 0.9f, cy - r * 0.7f), Size(r * 1.8f, r * 1.4f), CornerRadius(18f, 18f))
            drawRoundRect(Color.White, Offset(cx - r * 0.75f, cy - r * 0.55f), Size(r * 1.5f, r * 1.1f), CornerRadius(10f, 10f))
            drawLine(Color(0xFF5B8DEF), Offset(cx, cy - r * 0.55f), Offset(cx, cy + r * 0.55f), strokeWidth = 6f)
        }
        "clap" -> {
            val star = createStarPath(cx, cy, r * 1.05f, r * 0.5f, 5)
            drawPath(star, Color(0xFFFFB300))
            drawPath(star, Color(0xFF2D2218), style = Stroke(width = 5f))
        }
        else -> {
            // Clean friendly badge emblem for remaining Hindi items (sage, mortar, pigeon, thermos, etc.)
            drawCircle(accentColor.copy(alpha = 0.22f), r * 1.05f, Offset(cx, cy))
            drawCircle(accentColor, r * 0.72f, Offset(cx, cy))
            val innerStar = createStarPath(cx, cy, r * 0.42f, r * 0.2f, 5)
            drawPath(innerStar, Color.White)
        }
    }
}
