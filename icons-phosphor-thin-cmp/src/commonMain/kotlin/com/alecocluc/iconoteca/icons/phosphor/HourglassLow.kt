package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.HourglassLow: ImageVector
    get() {
        if (_HourglassLow != null) {
            return _HourglassLow!!
        }
        _HourglassLow = ImageVector.Builder(
            name = "HourglassLow",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(196f, 75.64f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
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
                close()
                moveTo(184f, 220f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(188f)
                horizontalLineTo(188f)
                verticalLineToRelative(28f)
                arcTo(4f, 4f, 0f, false, true, 184f, 220f)
                close()
                moveToRelative(4f, -40f)
                horizontalLineTo(68f)
                arcToRelative(4f, 4f, 0f, false, true, 1.6f, -3.2f)
                lineTo(128f, 133f)
                lineToRelative(58.42f, 44.16f)
                arcTo(4f, 4f, 0f, false, true, 188f, 180f)
                close()
                moveToRelative(0f, -104.36f)
                arcToRelative(4f, 4f, 0f, false, true, -1.59f, 3.19f)
                lineTo(128f, 123f)
                lineTo(69.6f, 79.2f)
                arcTo(4f, 4f, 0f, false, true, 68f, 76f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
            }
        }.build()
        return _HourglassLow!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassLow: ImageVector? = null
