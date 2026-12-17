package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.HourglassHigh: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 64f)
                verticalLineTo(75.64f)
                arcTo(8f, 8f, 0f, false, true, 188.82f, 82f)
                lineTo(128f, 128f)
                lineTo(67.2f, 82.4f)
                arcTo(8f, 8f, 0f, false, true, 64f, 76f)
                verticalLineTo(64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 24f)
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
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 184f, 24f)
                close()
                moveToRelative(0f, 16f)
                verticalLineTo(56f)
                horizontalLineTo(72f)
                verticalLineTo(40f)
                close()
                moveToRelative(0f, 176f)
                horizontalLineTo(72f)
                verticalLineTo(180f)
                lineToRelative(56f, -42f)
                lineToRelative(56f, 42.35f)
                close()
                moveToRelative(-56f, -98f)
                lineTo(72f, 76f)
                verticalLineTo(72f)
                horizontalLineTo(184f)
                verticalLineToRelative(3.64f)
                close()
            }
        }.build()
        return _HourglassHigh!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassHigh: ImageVector? = null
