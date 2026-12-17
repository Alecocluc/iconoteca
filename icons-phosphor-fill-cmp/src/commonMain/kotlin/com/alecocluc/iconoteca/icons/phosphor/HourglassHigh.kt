package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.HourglassHigh: ImageVector
    get() {
        if (_HourglassHigh != null) {
            return _HourglassHigh!!
        }
        _HourglassHigh = ImageVector.Builder(
            name = "HourglassHigh",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 75.64f)
                verticalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(72f)
                arcTo(16f, 16f, 0f, false, false, 56f, 40f)
                verticalLineTo(76f)
                arcToRelative(16.07f, 16.07f, 0f, false, false, 6.4f, 12.8f)
                lineTo(114.67f, 128f)
                lineTo(62.4f, 167.2f)
                arcTo(16.07f, 16.07f, 0f, false, false, 56f, 180f)
                verticalLineToRelative(36f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(184f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(180.36f)
                arcToRelative(16.09f, 16.09f, 0f, false, false, -6.35f, -12.77f)
                lineTo(141.27f, 128f)
                lineToRelative(52.38f, -39.59f)
                arcTo(16.09f, 16.09f, 0f, false, false, 200f, 75.64f)
                close()
                moveTo(184f, 40f)
                verticalLineTo(64f)
                horizontalLineTo(72f)
                verticalLineTo(40f)
                close()
                moveToRelative(0f, 176f)
                horizontalLineTo(72f)
                verticalLineTo(180f)
                lineToRelative(56f, -42f)
                lineToRelative(56f, 42.35f)
                close()
            }
        }.build()
        return _HourglassHigh!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassHigh: ImageVector? = null
