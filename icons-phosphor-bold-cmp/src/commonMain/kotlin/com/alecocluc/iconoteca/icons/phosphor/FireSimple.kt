package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FireSimple: ImageVector
    get() {
        if (_FireSimple != null) {
            return _FireSimple!!
        }
        _FireSimple = ImageVector.Builder(
            name = "FireSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(145.93f, 14.77f)
                arcTo(12f, 12f, 0f, false, false, 127f, 19.89f)
                lineTo(107.07f, 74.5f)
                lineTo(87.38f, 55.39f)
                arcToRelative(12f, 12f, 0f, false, false, -17.9f, 1.33f)
                curveTo(47.27f, 85.82f, 36f, 115.19f, 36f, 144f)
                arcToRelative(92f, 92f, 0f, false, false, 184f, 0f)
                curveTo(220f, 82.85f, 168.2f, 33.25f, 145.93f, 14.77f)
                close()
                moveTo(128f, 212f)
                arcToRelative(68.07f, 68.07f, 0f, false, true, -68f, -68f)
                curveToRelative(0f, -19.94f, 7f, -40.62f, 20.71f, -61.64f)
                lineToRelative(22.93f, 22.25f)
                arcToRelative(12f, 12f, 0f, false, false, 19.63f, -4.5f)
                lineToRelative(20.21f, -55.4f)
                curveTo(165.39f, 65.61f, 196f, 102.29f, 196f, 144f)
                arcTo(68.07f, 68.07f, 0f, false, true, 128f, 212f)
                close()
            }
        }.build()
        return _FireSimple!!
    }

@Suppress("ObjectPropertyName")
private var _FireSimple: ImageVector? = null
