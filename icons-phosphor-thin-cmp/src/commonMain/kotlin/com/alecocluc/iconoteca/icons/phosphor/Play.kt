package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Play: ImageVector
    get() {
        if (_Play != null) {
            return _Play!!
        }
        _Play = ImageVector.Builder(
            name = "Play",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230.32f, 117.9f)
                lineTo(86.24f, 29.79f)
                arcToRelative(11.91f, 11.91f, 0f, false, false, -12.17f, -0.23f)
                arcTo(11.71f, 11.71f, 0f, false, false, 68f, 39.89f)
                verticalLineTo(216.11f)
                arcToRelative(11.71f, 11.71f, 0f, false, false, 6.07f, 10.33f)
                arcToRelative(11.91f, 11.91f, 0f, false, false, 12.17f, -0.23f)
                lineTo(230.32f, 138.1f)
                arcToRelative(11.82f, 11.82f, 0f, false, false, 0f, -20.2f)
                close()
                moveToRelative(-4.18f, 13.37f)
                lineTo(82.06f, 219.39f)
                arcToRelative(4f, 4f, 0f, false, true, -4.07f, 0.07f)
                arcToRelative(3.77f, 3.77f, 0f, false, true, -2f, -3.35f)
                verticalLineTo(39.89f)
                arcToRelative(3.77f, 3.77f, 0f, false, true, 2f, -3.35f)
                arcToRelative(4f, 4f, 0f, false, true, 4.07f, 0.07f)
                lineToRelative(144.08f, 88.12f)
                arcToRelative(3.8f, 3.8f, 0f, false, true, 0f, 6.54f)
                close()
            }
        }.build()
        return _Play!!
    }

@Suppress("ObjectPropertyName")
private var _Play: ImageVector? = null
