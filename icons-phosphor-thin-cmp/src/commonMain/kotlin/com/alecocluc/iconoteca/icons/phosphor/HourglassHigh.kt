package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.HourglassHigh: ImageVector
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
                moveTo(184f, 28f)
                horizontalLineTo(72f)
                arcTo(12f, 12f, 0f, false, false, 60f, 40f)
                verticalLineTo(76f)
                arcToRelative(12f, 12f, 0f, false, false, 4.8f, 9.6f)
                lineTo(121.33f, 128f)
                lineTo(64.8f, 170.4f)
                arcTo(12f, 12f, 0f, false, false, 60f, 180f)
                verticalLineToRelative(36f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(180.36f)
                arcToRelative(12.05f, 12.05f, 0f, false, false, -4.76f, -9.57f)
                lineTo(134.63f, 128f)
                lineToRelative(56.61f, -42.79f)
                arcTo(12.05f, 12.05f, 0f, false, false, 196f, 75.64f)
                verticalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 184f, 28f)
                close()
                moveTo(72f, 36f)
                horizontalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(60f)
                horizontalLineTo(68f)
                verticalLineTo(40f)
                arcTo(4f, 4f, 0f, false, true, 72f, 36f)
                close()
                moveTo(188f, 180.36f)
                verticalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(180f)
                arcToRelative(4f, 4f, 0f, false, true, 1.6f, -3.2f)
                lineTo(128f, 133f)
                lineToRelative(58.42f, 44.16f)
                arcTo(4f, 4f, 0f, false, true, 188f, 180.36f)
                close()
                moveTo(186.41f, 78.83f)
                lineTo(128f, 123f)
                lineTo(69.6f, 79.2f)
                arcTo(4f, 4f, 0f, false, true, 68f, 76f)
                verticalLineTo(68f)
                horizontalLineTo(188f)
                verticalLineToRelative(7.64f)
                arcTo(4f, 4f, 0f, false, true, 186.41f, 78.83f)
                close()
            }
        }.build()
        return _HourglassHigh!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassHigh: ImageVector? = null
