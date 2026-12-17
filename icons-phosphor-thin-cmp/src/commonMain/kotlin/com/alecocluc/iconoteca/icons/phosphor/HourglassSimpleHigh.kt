package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.HourglassSimpleHigh: ImageVector
    get() {
        if (_HourglassSimpleHigh != null) {
            return _HourglassSimpleHigh!!
        }
        _HourglassSimpleHigh = ImageVector.Builder(
            name = "HourglassSimpleHigh",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(133.78f, 128f)
                lineToRelative(74.68f, -71.51f)
                arcTo(12f, 12f, 0f, false, false, 200f, 36f)
                horizontalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, false, -8.49f, 20.49f)
                lineToRelative(0.07f, 0.06f)
                lineTo(122.22f, 128f)
                lineTo(47.61f, 199.45f)
                lineToRelative(-0.07f, 0.06f)
                arcTo(12f, 12f, 0f, false, false, 56f, 220f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 8.42f, -20.55f)
                close()
                moveTo(79.49f, 76f)
                horizontalLineToRelative(97f)
                lineTo(128f, 122.46f)
                close()
                moveTo(52.33f, 46.47f)
                arcTo(3.93f, 3.93f, 0f, false, true, 56f, 44f)
                horizontalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, true, 2.89f, 6.77f)
                lineTo(184.87f, 68f)
                horizontalLineTo(71.13f)
                lineToRelative(-18f, -17.2f)
                arcTo(3.92f, 3.92f, 0f, false, true, 52.33f, 46.47f)
                close()
                moveTo(203.67f, 209.53f)
                arcTo(3.93f, 3.93f, 0f, false, true, 200f, 212f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -2.86f, -6.8f)
                lineTo(128f, 133.54f)
                lineToRelative(74.8f, 71.63f)
                arcTo(3.93f, 3.93f, 0f, false, true, 203.67f, 209.53f)
                close()
            }
        }.build()
        return _HourglassSimpleHigh!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassSimpleHigh: ImageVector? = null
