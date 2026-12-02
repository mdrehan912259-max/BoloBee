package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun ObjectIllustration(
    illustrationKey: String,
    accentColor: Color,
    contentDescriptionText: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.semantics { contentDescription = contentDescriptionText }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            when (illustrationKey) {
                "apple" -> drawApple()
                "ball" -> drawBall()
                "cat" -> drawCat()
                "dog" -> drawDog()
                "elephant" -> drawElephant()
                "fish" -> drawFish()
                "grapes" -> drawGrapes()
                "hat" -> drawHat()
                "icecream" -> drawIceCream()
                "jug" -> drawJug()
                "kite" -> drawKite()
                "lion" -> drawLion()
                "mango" -> drawMango()
                "nest" -> drawNest()
                "orange" -> drawOrange()
                "parrot" -> drawParrot()
                "queen" -> drawQueenCrown()
                "rabbit" -> drawRabbit()
                "sun" -> drawSun()
                "tiger" -> drawTiger()
                "umbrella" -> drawUmbrella()
                "van" -> drawVan()
                "watch" -> drawWatch()
                "xylophone" -> drawXylophone()
                "yak" -> drawYak()
                "zebra" -> drawZebra()
                else -> drawHindiExtraIllustration(illustrationKey, accentColor)
            }
        }
    }
}

@Composable
fun ShapeIllustration(
    shapeId: String,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val cx = w / 2f
        val cy = h / 2f
        val r = minOf(w, h) * 0.36f
        val stroke = Stroke(width = minOf(w, h) * 0.04f)
        val borderColor = Color(0xFF2D2218)

        when (shapeId) {
            "circle" -> {
                drawCircle(accentColor, radius = r, center = Offset(cx, cy))
                drawCircle(borderColor, radius = r, center = Offset(cx, cy), style = stroke)
            }
            "square" -> {
                val side = r * 1.8f
                val tl = Offset(cx - side / 2f, cy - side / 2f)
                drawRoundRect(accentColor, tl, Size(side, side), CornerRadius(18f, 18f))
                drawRoundRect(borderColor, tl, Size(side, side), CornerRadius(18f, 18f), style = stroke)
            }
            "triangle" -> {
                val path = Path().apply {
                    moveTo(cx, cy - r)
                    lineTo(cx + r, cy + r * 0.85f)
                    lineTo(cx - r, cy + r * 0.85f)
                    close()
                }
                drawPath(path, accentColor)
                drawPath(path, borderColor, style = stroke)
            }
            "rectangle" -> {
                val rw = r * 2.3f
                val rh = r * 1.35f
                val tl = Offset(cx - rw / 2f, cy - rh / 2f)
                drawRoundRect(accentColor, tl, Size(rw, rh), CornerRadius(16f, 16f))
                drawRoundRect(borderColor, tl, Size(rw, rh), CornerRadius(16f, 16f), style = stroke)
            }
            "star" -> {
                val path = createStarPath(cx, cy, r * 1.1f, r * 0.48f, 5)
                drawPath(path, accentColor)
                drawPath(path, borderColor, style = stroke)
            }
            "heart" -> {
                val path = Path().apply {
                    moveTo(cx, cy + r * 0.9f)
                    cubicTo(cx - r * 1.4f, cy + r * 0.1f, cx - r * 0.9f, cy - r * 1.0f, cx, cy - r * 0.35f)
                    cubicTo(cx + r * 0.9f, cy - r * 1.0f, cx + r * 1.4f, cy + r * 0.1f, cx, cy + r * 0.9f)
                    close()
                }
                drawPath(path, accentColor)
                drawPath(path, borderColor, style = stroke)
            }
            "oval" -> {
                val ow = r * 2.2f
                val oh = r * 1.45f
                val tl = Offset(cx - ow / 2f, cy - oh / 2f)
                drawOval(accentColor, tl, Size(ow, oh))
                drawOval(borderColor, tl, Size(ow, oh), style = stroke)
            }
            "diamond" -> {
                val path = Path().apply {
                    moveTo(cx, cy - r * 1.05f)
                    lineTo(cx + r * 0.85f, cy)
                    lineTo(cx, cy + r * 1.05f)
                    lineTo(cx - r * 0.85f, cy)
                    close()
                }
                drawPath(path, accentColor)
                drawPath(path, borderColor, style = stroke)
            }
        }
    }
}

internal fun createStarPath(cx: Float, cy: Float, outerR: Float, innerR: Float, points: Int): Path {
    val path = Path()
    val step = PI / points
    for (i in 0 until points * 2) {
        val rad = if (i % 2 == 0) outerR else innerR
        val angle = i * step - PI / 2.0
        val x = cx + (rad * cos(angle)).toFloat()
        val y = cy + (rad * sin(angle)).toFloat()
        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    path.close()
    return path
}

private fun DrawScope.drawApple() {
    val cx = size.width / 2f
    val cy = size.height * 0.56f
    val r = minOf(size.width, size.height) * 0.30f
    drawCircle(Color(0xFFE53935), radius = r, center = Offset(cx - r * 0.28f, cy))
    drawCircle(Color(0xFFE53935), radius = r, center = Offset(cx + r * 0.28f, cy))
    drawCircle(Color(0xFFFF8A80).copy(alpha = 0.45f), radius = r * 0.28f, center = Offset(cx - r * 0.48f, cy - r * 0.35f))
    drawLine(Color(0xFF5D4037), Offset(cx, cy - r * 0.7f), Offset(cx + r * 0.12f, cy - r * 1.25f), strokeWidth = r * 0.16f, cap = StrokeCap.Round)
    val leaf = Path().apply {
        moveTo(cx + r * 0.08f, cy - r * 1.02f)
        quadraticTo(cx + r * 0.75f, cy - r * 1.35f, cx + r * 0.65f, cy - r * 0.78f)
        close()
    }
    drawPath(leaf, Color(0xFF43A047))
}

private fun DrawScope.drawBall() {
    val cx = size.width / 2f
    val cy = size.height / 2f
    val r = minOf(size.width, size.height) * 0.36f
    drawCircle(Color(0xFF42A5F5), radius = r, center = Offset(cx, cy))
    drawArc(Color(0xFFFFCA28), -35f, 70f, true, Offset(cx - r, cy - r), Size(r * 2, r * 2))
    drawArc(Color(0xFFFF5252), 145f, 70f, true, Offset(cx - r, cy - r), Size(r * 2, r * 2))
    drawCircle(Color.White, radius = r * 0.25f, center = Offset(cx, cy))
    drawCircle(Color(0xFF2D2218), radius = r, center = Offset(cx, cy), style = Stroke(width = r * 0.08f))
}

private fun DrawScope.drawCat() {
    val cx = size.width / 2f
    val cy = size.height * 0.56f
    val r = minOf(size.width, size.height) * 0.29f
    val fur = Color(0xFFFFB74D)
    val earL = Path().apply { moveTo(cx - r * 0.8f, cy - r * 0.35f); lineTo(cx - r * 0.95f, cy - r * 1.2f); lineTo(cx - r * 0.2f, cy - r * 0.8f); close() }
    val earR = Path().apply { moveTo(cx + r * 0.8f, cy - r * 0.35f); lineTo(cx + r * 0.95f, cy - r * 1.2f); lineTo(cx + r * 0.2f, cy - r * 0.8f); close() }
    drawPath(earL, fur); drawPath(earR, fur)
    drawCircle(fur, r, Offset(cx, cy))
    drawCircle(Color(0xFF2D2218), r * 0.12f, Offset(cx - r * 0.36f, cy - r * 0.1f))
    drawCircle(Color(0xFF2D2218), r * 0.12f, Offset(cx + r * 0.36f, cy - r * 0.1f))
    drawCircle(Color(0xFFF06292), r * 0.11f, Offset(cx, cy + r * 0.18f))
    drawLine(Color(0xFF2D2218), Offset(cx - r * 0.5f, cy + r * 0.15f), Offset(cx - r * 1.1f, cy + r * 0.05f), strokeWidth = 5f)
    drawLine(Color(0xFF2D2218), Offset(cx - r * 0.5f, cy + r * 0.3f), Offset(cx - r * 1.1f, cy + r * 0.35f), strokeWidth = 5f)
    drawLine(Color(0xFF2D2218), Offset(cx + r * 0.5f, cy + r * 0.15f), Offset(cx + r * 1.1f, cy + r * 0.05f), strokeWidth = 5f)
    drawLine(Color(0xFF2D2218), Offset(cx + r * 0.5f, cy + r * 0.3f), Offset(cx + r * 1.1f, cy + r * 0.35f), strokeWidth = 5f)
}

private fun DrawScope.drawDog() {
    val cx = size.width / 2f
    val cy = size.height * 0.54f
    val r = minOf(size.width, size.height) * 0.29f
    drawOval(Color(0xFF6D4C41), Offset(cx - r * 1.2f, cy - r * 0.5f), Size(r * 0.55f, r * 1.25f))
    drawOval(Color(0xFF6D4C41), Offset(cx + r * 0.65f, cy - r * 0.5f), Size(r * 0.55f, r * 1.25f))
    drawCircle(Color(0xFFA1887F), r, Offset(cx, cy))
    drawCircle(Color(0xFF2D2218), r * 0.12f, Offset(cx - r * 0.35f, cy - r * 0.15f))
    drawCircle(Color(0xFF2D2218), r * 0.12f, Offset(cx + r * 0.35f, cy - r * 0.15f))
    drawOval(Color(0xFFFFCCBC), Offset(cx - r * 0.45f, cy + r * 0.02f), Size(r * 0.9f, r * 0.65f))
    drawCircle(Color(0xFF2D2218), r * 0.16f, Offset(cx, cy + r * 0.22f))
}

internal fun DrawScope.drawElephant() {
    val cx = size.width / 2f
    val cy = size.height * 0.52f
    val r = minOf(size.width, size.height) * 0.28f
    val grey = Color(0xFF90A4AE)
    drawOval(grey, Offset(cx - r * 1.35f, cy - r * 0.7f), Size(r * 0.9f, r * 1.3f))
    drawOval(grey, Offset(cx + r * 0.45f, cy - r * 0.7f), Size(r * 0.9f, r * 1.3f))
    drawCircle(grey, r, Offset(cx, cy))
    val trunk = Path().apply {
        moveTo(cx - r * 0.15f, cy + r * 0.2f)
        quadraticTo(cx, cy + r * 1.3f, cx + r * 0.55f, cy + r * 1.0f)
    }
    drawPath(trunk, grey, style = Stroke(width = r * 0.32f, cap = StrokeCap.Round))
    drawCircle(Color(0xFF2D2218), r * 0.11f, Offset(cx - r * 0.38f, cy - r * 0.18f))
    drawCircle(Color(0xFF2D2218), r * 0.11f, Offset(cx + r * 0.38f, cy - r * 0.18f))
}

internal fun DrawScope.drawFish() {
    val cx = size.width / 2f
    val cy = size.height / 2f
    val r = minOf(size.width, size.height) * 0.32f
    val tail = Path().apply {
        moveTo(cx - r * 0.8f, cy)
        lineTo(cx - r * 1.45f, cy - r * 0.65f)
        lineTo(cx - r * 1.45f, cy + r * 0.65f)
        close()
    }
    drawPath(tail, Color(0xFFFF9800))
    drawOval(Color(0xFF29B6F6), Offset(cx - r, cy - r * 0.68f), Size(r * 2.1f, r * 1.36f))
    drawCircle(Color.White, r * 0.22f, Offset(cx + r * 0.55f, cy - r * 0.15f))
    drawCircle(Color(0xFF2D2218), r * 0.11f, Offset(cx + r * 0.58f, cy - r * 0.15f))
}

internal fun DrawScope.drawGrapes() {
    val cx = size.width / 2f
    val cy = size.height * 0.36f
    val r = minOf(size.width, size.height) * 0.12f
    val purple = Color(0xFF8E24AA)
    drawLine(Color(0xFF5D4037), Offset(cx, cy - r * 2f), Offset(cx, cy - r * 0.5f), strokeWidth = 8f, cap = StrokeCap.Round)
    val pts = listOf(
        Offset(cx - r * 1.2f, cy), Offset(cx, cy), Offset(cx + r * 1.2f, cy),
        Offset(cx - r * 0.6f, cy + r * 1.5f), Offset(cx + r * 0.6f, cy + r * 1.5f),
        Offset(cx, cy + r * 3.0f)
    )
    pts.forEach {
        drawCircle(purple, r * 0.95f, it)
        drawCircle(Color(0xFFCE93D8).copy(alpha = 0.5f), r * 0.28f, Offset(it.x - r * 0.25f, it.y - r * 0.25f))
    }
}

private fun DrawScope.drawHat() {
    val cx = size.width / 2f
    val cy = size.height * 0.56f
    val r = minOf(size.width, size.height) * 0.35f
    drawRoundRect(Color(0xFFFFB300), Offset(cx - r * 0.72f, cy - r * 0.95f), Size(r * 1.44f, r * 1.05f), CornerRadius(32f, 32f))
    drawRect(Color(0xFFE53935), Offset(cx - r * 0.72f, cy - r * 0.22f), Size(r * 1.44f, r * 0.25f))
    drawOval(Color(0xFFFFCA28), Offset(cx - r * 1.25f, cy - r * 0.05f), Size(r * 2.5f, r * 0.45f))
}

private fun DrawScope.drawIceCream() {
    val cx = size.width / 2f
    val cy = size.height * 0.48f
    val r = minOf(size.width, size.height) * 0.28f
    val cone = Path().apply {
        moveTo(cx - r * 0.85f, cy)
        lineTo(cx + r * 0.85f, cy)
        lineTo(cx, cy + r * 1.65f)
        close()
    }
    drawPath(cone, Color(0xFFFFCC80))
    drawCircle(Color(0xFFF48FB1), r * 0.72f, Offset(cx - r * 0.32f, cy - r * 0.35f))
    drawCircle(Color(0xFF80DEEA), r * 0.72f, Offset(cx + r * 0.32f, cy - r * 0.35f))
    drawCircle(Color(0xFFFFF59D), r * 0.65f, Offset(cx, cy - r * 0.88f))
    drawCircle(Color(0xFFE53935), r * 0.2f, Offset(cx, cy - r * 1.55f))
}

private fun DrawScope.drawJug() {
    val cx = size.width / 2f
    val cy = size.height * 0.54f
    val r = minOf(size.width, size.height) * 0.3f
    drawCircle(Color(0xFF29B6F6), r * 1.15f, Offset(cx + r * 0.5f, cy - r * 0.1f), style = Stroke(width = r * 0.22f))
    drawRoundRect(Color(0xFF0288D1), Offset(cx - r * 0.75f, cy - r * 0.9f), Size(r * 1.5f, r * 1.95f), CornerRadius(38f, 38f))
    drawRect(Color(0xFF81D4FA), Offset(cx - r * 0.5f, cy - r * 0.3f), Size(r, r * 0.9f))
}

internal fun DrawScope.drawKite() {
    val cx = size.width / 2f
    val cy = size.height * 0.44f
    val r = minOf(size.width, size.height) * 0.32f
    val p = Path().apply {
        moveTo(cx, cy - r)
        lineTo(cx + r * 0.9f, cy)
        lineTo(cx, cy + r * 1.15f)
        lineTo(cx - r * 0.9f, cy)
        close()
    }
    drawPath(p, Color(0xFFFF5252))
    drawLine(Color.White, Offset(cx, cy - r), Offset(cx, cy + r * 1.15f), strokeWidth = 5f)
    drawLine(Color.White, Offset(cx - r * 0.9f, cy), Offset(cx + r * 0.9f, cy), strokeWidth = 5f)
    val tail = Path().apply {
        moveTo(cx, cy + r * 1.15f)
        quadraticTo(cx - r * 0.4f, cy + r * 1.5f, cx + r * 0.2f, cy + r * 1.75f)
    }
    drawPath(tail, Color(0xFFFFB300), style = Stroke(width = 6f, cap = StrokeCap.Round))
}

private fun DrawScope.drawLion() {
    val cx = size.width / 2f
    val cy = size.height / 2f
    val r = minOf(size.width, size.height) * 0.34f
    for (i in 0 until 12) {
        val a = i * (2 * PI / 12)
        drawCircle(Color(0xFFE65100), r * 0.36f, Offset(cx + (r * 0.78f * cos(a)).toFloat(), cy + (r * 0.78f * sin(a)).toFloat()))
    }
    drawCircle(Color(0xFFFFCA28), r * 0.72f, Offset(cx, cy))
    drawCircle(Color(0xFF2D2218), r * 0.1f, Offset(cx - r * 0.26f, cy - r * 0.1f))
    drawCircle(Color(0xFF2D2218), r * 0.1f, Offset(cx + r * 0.26f, cy - r * 0.1f))
    drawCircle(Color(0xFF5D4037), r * 0.14f, Offset(cx, cy + r * 0.15f))
}

internal fun DrawScope.drawMango() {
    val cx = size.width / 2f
    val cy = size.height * 0.54f
    val r = minOf(size.width, size.height) * 0.32f
    drawOval(Color(0xFFFFB300), Offset(cx - r * 0.78f, cy - r), Size(r * 1.55f, r * 2.0f))
    drawOval(Color(0xFFFF6F00).copy(alpha = 0.45f), Offset(cx - r * 0.3f, cy - r * 0.5f), Size(r * 0.85f, r * 1.1f))
    drawLine(Color(0xFF5D4037), Offset(cx, cy - r), Offset(cx + r * 0.2f, cy - r * 1.35f), strokeWidth = 8f, cap = StrokeCap.Round)
    drawOval(Color(0xFF43A047), Offset(cx + r * 0.05f, cy - r * 1.25f), Size(r * 0.65f, r * 0.32f))
}

private fun DrawScope.drawNest() {
    val cx = size.width / 2f
    val cy = size.height * 0.62f
    val r = minOf(size.width, size.height) * 0.34f
    drawCircle(Color(0xFFFFF9C4), r * 0.34f, Offset(cx - r * 0.35f, cy - r * 0.35f))
    drawCircle(Color(0xFFE1F5FE), r * 0.34f, Offset(cx + r * 0.35f, cy - r * 0.35f))
    drawCircle(Color(0xFFFFCCBC), r * 0.34f, Offset(cx, cy - r * 0.48f))
    drawArc(Color(0xFF8D6E63), 0f, 180f, true, Offset(cx - r, cy - r * 0.55f), Size(r * 2f, r * 1.4f))
}

private fun DrawScope.drawOrange() {
    val cx = size.width / 2f
    val cy = size.height * 0.54f
    val r = minOf(size.width, size.height) * 0.33f
    drawCircle(Color(0xFFFF9800), r, Offset(cx, cy))
    drawOval(Color(0xFF43A047), Offset(cx, cy - r * 1.22f), Size(r * 0.55f, r * 0.28f))
}

private fun DrawScope.drawParrot() {
    val cx = size.width / 2f
    val cy = size.height * 0.52f
    val r = minOf(size.width, size.height) * 0.3f
    drawOval(Color(0xFF4CAF50), Offset(cx - r * 0.65f, cy - r * 0.9f), Size(r * 1.25f, r * 1.85f))
    drawCircle(Color(0xFFE53935), r * 0.45f, Offset(cx + r * 0.65f, cy - r * 0.45f))
    drawCircle(Color.White, r * 0.18f, Offset(cx + r * 0.18f, cy - r * 0.52f))
    drawCircle(Color(0xFF2D2218), r * 0.09f, Offset(cx + r * 0.2f, cy - r * 0.52f))
}

private fun DrawScope.drawQueenCrown() {
    val cx = size.width / 2f
    val cy = size.height * 0.58f
    val r = minOf(size.width, size.height) * 0.34f
    val crown = Path().apply {
        moveTo(cx - r, cy + r * 0.5f)
        lineTo(cx - r * 1.1f, cy - r * 0.55f)
        lineTo(cx - r * 0.4f, cy)
        lineTo(cx, cy - r * 0.8f)
        lineTo(cx + r * 0.4f, cy)
        lineTo(cx + r * 1.1f, cy - r * 0.55f)
        lineTo(cx + r, cy + r * 0.5f)
        close()
    }
    drawPath(crown, Color(0xFFFFCA28))
    drawCircle(Color(0xFFE91E63), r * 0.15f, Offset(cx, cy - r * 0.85f))
    drawCircle(Color(0xFF29B6F6), r * 0.14f, Offset(cx - r * 1.1f, cy - r * 0.6f))
    drawCircle(Color(0xFF29B6F6), r * 0.14f, Offset(cx + r * 1.1f, cy - r * 0.6f))
}

internal fun DrawScope.drawRabbit() {
    val cx = size.width / 2f
    val cy = size.height * 0.60f
    val r = minOf(size.width, size.height) * 0.26f
    drawOval(Color(0xFFFCE4EC), Offset(cx - r * 0.72f, cy - r * 1.95f), Size(r * 0.5f, r * 1.4f))
    drawOval(Color(0xFFFCE4EC), Offset(cx + r * 0.22f, cy - r * 1.95f), Size(r * 0.5f, r * 1.4f))
    drawCircle(Color.White, r, Offset(cx, cy))
    drawCircle(Color(0xFF2D2218), r, Offset(cx, cy), style = Stroke(width = 4f))
    drawCircle(Color(0xFF2D2218), r * 0.12f, Offset(cx - r * 0.35f, cy - r * 0.15f))
    drawCircle(Color(0xFF2D2218), r * 0.12f, Offset(cx + r * 0.35f, cy - r * 0.15f))
    drawCircle(Color(0xFFF06292), r * 0.12f, Offset(cx, cy + r * 0.15f))
}

internal fun DrawScope.drawSun() {
    val cx = size.width / 2f
    val cy = size.height / 2f
    val r = minOf(size.width, size.height) * 0.26f
    for (i in 0 until 10) {
        val a = i * (2 * PI / 10)
        drawLine(
            Color(0xFFFFB300),
            Offset(cx + (r * 1.15f * cos(a)).toFloat(), cy + (r * 1.15f * sin(a)).toFloat()),
            Offset(cx + (r * 1.55f * cos(a)).toFloat(), cy + (r * 1.55f * sin(a)).toFloat()),
            strokeWidth = r * 0.18f,
            cap = StrokeCap.Round
        )
    }
    drawCircle(Color(0xFFFFD54F), r, Offset(cx, cy))
}

private fun DrawScope.drawTiger() {
    val cx = size.width / 2f
    val cy = size.height * 0.55f
    val r = minOf(size.width, size.height) * 0.3f
    drawCircle(Color(0xFFFF9800), r * 0.34f, Offset(cx - r * 0.72f, cy - r * 0.72f))
    drawCircle(Color(0xFFFF9800), r * 0.34f, Offset(cx + r * 0.72f, cy - r * 0.72f))
    drawCircle(Color(0xFFFF9800), r, Offset(cx, cy))
    drawLine(Color(0xFF2D2218), Offset(cx - r * 0.25f, cy - r * 0.85f), Offset(cx - r * 0.1f, cy - r * 0.45f), strokeWidth = 6f)
    drawLine(Color(0xFF2D2218), Offset(cx + r * 0.25f, cy - r * 0.85f), Offset(cx + r * 0.1f, cy - r * 0.45f), strokeWidth = 6f)
    drawCircle(Color(0xFF2D2218), r * 0.11f, Offset(cx - r * 0.35f, cy - r * 0.1f))
    drawCircle(Color(0xFF2D2218), r * 0.11f, Offset(cx + r * 0.35f, cy - r * 0.1f))
    drawCircle(Color(0xFFE53935), r * 0.14f, Offset(cx, cy + r * 0.2f))
}

internal fun DrawScope.drawUmbrella() {
    val cx = size.width / 2f
    val cy = size.height * 0.52f
    val r = minOf(size.width, size.height) * 0.36f
    drawLine(Color(0xFF5D4037), Offset(cx, cy - r * 0.1f), Offset(cx, cy + r * 0.9f), strokeWidth = 8f, cap = StrokeCap.Round)
    drawArc(Color(0xFF5B8DEF), 180f, 180f, true, Offset(cx - r, cy - r * 0.95f), Size(r * 2f, r * 1.7f))
    drawArc(Color(0xFFFFB300), 230f, 80f, true, Offset(cx - r, cy - r * 0.95f), Size(r * 2f, r * 1.7f))
}

private fun DrawScope.drawVan() {
    val cx = size.width / 2f
    val cy = size.height * 0.55f
    val r = minOf(size.width, size.height) * 0.35f
    drawRoundRect(Color(0xFF2EC4B6), Offset(cx - r, cy - r * 0.65f), Size(r * 2f, r * 1.15f), CornerRadius(24f, 24f))
    drawRoundRect(Color(0xFFE0F7FA), Offset(cx + r * 0.15f, cy - r * 0.45f), Size(r * 0.65f, r * 0.5f), CornerRadius(12f, 12f))
    drawCircle(Color(0xFF2D2218), r * 0.28f, Offset(cx - r * 0.55f, cy + r * 0.52f))
    drawCircle(Color(0xFF2D2218), r * 0.28f, Offset(cx + r * 0.55f, cy + r * 0.52f))
}

internal fun DrawScope.drawWatch() {
    val cx = size.width / 2f
    val cy = size.height / 2f
    val r = minOf(size.width, size.height) * 0.28f
    drawRect(Color(0xFF3F51B5), Offset(cx - r * 0.42f, cy - r * 1.45f), Size(r * 0.84f, r * 2.9f))
    drawCircle(Color.White, r, Offset(cx, cy))
    drawCircle(Color(0xFF3F51B5), r, Offset(cx, cy), style = Stroke(width = r * 0.16f))
    drawLine(Color(0xFF2D2218), Offset(cx, cy), Offset(cx, cy - r * 0.55f), strokeWidth = 6f, cap = StrokeCap.Round)
    drawLine(Color(0xFFFF5252), Offset(cx, cy), Offset(cx + r * 0.45f, cy), strokeWidth = 5f, cap = StrokeCap.Round)
}

private fun DrawScope.drawXylophone() {
    val cx = size.width / 2f
    val cy = size.height / 2f
    val r = minOf(size.width, size.height) * 0.38f
    val barColors = listOf(Color(0xFFFF5252), Color(0xFFFFB300), Color(0xFF4CAF50), Color(0xFF29B6F6), Color(0xFF9B5DE5))
    barColors.forEachIndexed { idx, color ->
        val x = cx - r * 0.85f + idx * (r * 0.4f)
        val bh = r * (1.4f - idx * 0.15f)
        drawRoundRect(color, Offset(x, cy - bh / 2f), Size(r * 0.3f, bh), CornerRadius(10f, 10f))
    }
}

private fun DrawScope.drawYak() {
    val cx = size.width / 2f
    val cy = size.height * 0.56f
    val r = minOf(size.width, size.height) * 0.3f
    drawCircle(Color(0xFF5D4037), r, Offset(cx, cy))
    drawArc(Color(0xFFFFF8E1), 180f, 180f, false, Offset(cx - r * 1.15f, cy - r * 1.2f), Size(r * 2.3f, r * 1.0f), style = Stroke(width = r * 0.2f, cap = StrokeCap.Round))
    drawCircle(Color.White, r * 0.14f, Offset(cx - r * 0.32f, cy - r * 0.1f))
    drawCircle(Color.White, r * 0.14f, Offset(cx + r * 0.32f, cy - r * 0.1f))
    drawCircle(Color(0xFF2D2218), r * 0.07f, Offset(cx - r * 0.32f, cy - r * 0.1f))
    drawCircle(Color(0xFF2D2218), r * 0.07f, Offset(cx + r * 0.32f, cy - r * 0.1f))
}

private fun DrawScope.drawZebra() {
    val cx = size.width / 2f
    val cy = size.height * 0.55f
    val r = minOf(size.width, size.height) * 0.3f
    drawCircle(Color.White, r, Offset(cx, cy))
    drawCircle(Color(0xFF2D2218), r, Offset(cx, cy), style = Stroke(width = 5f))
    drawLine(Color(0xFF2D2218), Offset(cx - r * 0.6f, cy - r * 0.5f), Offset(cx, cy - r * 0.25f), strokeWidth = 8f)
    drawLine(Color(0xFF2D2218), Offset(cx + r * 0.6f, cy - r * 0.5f), Offset(cx, cy - r * 0.25f), strokeWidth = 8f)
    drawCircle(Color(0xFF2D2218), r * 0.1f, Offset(cx - r * 0.35f, cy - r * 0.08f))
    drawCircle(Color(0xFF2D2218), r * 0.1f, Offset(cx + r * 0.35f, cy - r * 0.08f))
    drawOval(Color(0xFFB0BEC5), Offset(cx - r * 0.45f, cy + r * 0.15f), Size(r * 0.9f, r * 0.6f))
}
