package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Sneaker: ImageVector
    get() {
        if (_Sneaker != null) {
            return _Sneaker!!
        }
        _Sneaker = ImageVector.Builder(
            name = "Sneaker",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(255.8f, 162.93f)
                lineToRelative(0f, -0.31f)
                arcTo(43.94f, 43.94f, 0f, false, false, 226f, 125.36f)
                lineToRelative(-56.62f, -20.2f)
                lineToRelative(-0.24f, -0.09f)
                arcToRelative(20f, 20f, 0f, false, true, -11.92f, -10.78f)
                lineTo(134.06f, 40f)
                lineToRelative(-0.06f, -0.16f)
                arcTo(20.06f, 20.06f, 0f, false, false, 108.89f, 29.2f)
                lineTo(33.17f, 56.73f)
                arcTo(20.07f, 20.07f, 0f, false, false, 20f, 75.53f)
                verticalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(236f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(167.06f)
                curveTo(256f, 165.67f, 255.93f, 164.3f, 255.8f, 162.93f)
                close()
                moveTo(113.53f, 53.05f)
                lineToRelative(6f, 14f)
                lineTo(103.9f, 72.72f)
                arcToRelative(12f, 12f, 0f, true, false, 8.2f, 22.55f)
                lineTo(129f, 89.14f)
                lineToRelative(4.54f, 10.63f)
                lineToRelative(-13.6f, 5f)
                arcTo(12f, 12f, 0f, false, false, 124f, 128f)
                arcToRelative(11.79f, 11.79f, 0f, false, false, 4.1f, -0.73f)
                lineToRelative(19.57f, -7.11f)
                arcToRelative(43.86f, 43.86f, 0f, false, false, 13.8f, 7.64f)
                lineTo(218.09f, 148f)
                lineToRelative(0.23f, 0.08f)
                arcToRelative(19.89f, 19.89f, 0f, false, true, 6.84f, 3.91f)
                horizontalLineTo(44f)
                verticalLineTo(78.33f)
                close()
                moveTo(44f, 188f)
                verticalLineTo(176f)
                horizontalLineTo(232f)
                verticalLineToRelative(12f)
                close()
            }
        }.build()
        return _Sneaker!!
    }

@Suppress("ObjectPropertyName")
private var _Sneaker: ImageVector? = null
