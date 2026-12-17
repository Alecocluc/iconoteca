package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Fish: ImageVector
    get() {
        if (_Fish != null) {
            return _Fish!!
        }
        _Fish = ImageVector.Builder(
            name = "Fish",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168.06f, 75.94f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 168.06f, 75.94f)
                close()
                moveToRelative(39.87f, 81f)
                curveToRelative(-20.76f, 26.37f, -53.85f, 40.74f, -98.41f, 42.77f)
                lineToRelative(-22f, 51.42f)
                arcTo(8f, 8f, 0f, false, true, 80.13f, 256f)
                lineToRelative(-0.51f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -7.19f, -5.78f)
                lineTo(57.62f, 198.37f)
                lineTo(5.8f, 183.53f)
                arcToRelative(8f, 8f, 0f, false, true, -1f, -15.05f)
                lineToRelative(51.43f, -22f)
                curveToRelative(2f, -44.57f, 16.41f, -77.66f, 42.79f, -98.41f)
                curveToRelative(43.21f, -34f, 104.91f, -22.83f, 116.84f, -20.25f)
                arcToRelative(16f, 16f, 0f, false, true, 12.26f, 12.26f)
                curveTo(230.76f, 52f, 241.94f, 113.76f, 207.93f, 157f)
                close()
                moveToRelative(4.6f, -113.49f)
                curveToRelative(-10.71f, -2.32f, -66f, -12.39f, -103.57f, 17.18f)
                arcTo(80.9f, 80.9f, 0f, false, false, 96.13f, 73.32f)
                arcToRelative(36f, 36f, 0f, false, false, 39.36f, 38.47f)
                arcToRelative(8f, 8f, 0f, false, true, 8.72f, 8.72f)
                arcToRelative(36f, 36f, 0f, false, false, 38.49f, 39.36f)
                arcToRelative(80.64f, 80.64f, 0f, false, false, 12.65f, -12.81f)
                curveTo(224.92f, 109.49f, 214.85f, 54.18f, 212.53f, 43.47f)
                close()
            }
        }.build()
        return _Fish!!
    }

@Suppress("ObjectPropertyName")
private var _Fish: ImageVector? = null
