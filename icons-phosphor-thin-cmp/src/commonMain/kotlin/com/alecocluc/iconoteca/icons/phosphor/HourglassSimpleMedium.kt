package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.HourglassSimpleMedium: ImageVector
    get() {
        if (_HourglassSimpleMedium != null) {
            return _HourglassSimpleMedium!!
        }
        _HourglassSimpleMedium = ImageVector.Builder(
            name = "HourglassSimpleMedium",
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
                moveTo(87.84f, 84f)
                horizontalLineToRelative(80.32f)
                lineTo(128f, 122.46f)
                close()
                moveTo(52.33f, 46.47f)
                arcTo(3.93f, 3.93f, 0f, false, true, 56f, 44f)
                horizontalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, true, 2.89f, 6.77f)
                lineTo(176.51f, 76f)
                horizontalLineToRelative(-97f)
                lineTo(53.17f, 50.8f)
                arcTo(3.92f, 3.92f, 0f, false, true, 52.33f, 46.47f)
                close()
                moveTo(203.67f, 209.53f)
                arcTo(3.93f, 3.93f, 0f, false, true, 200f, 212f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -2.86f, -6.8f)
                lineTo(124f, 137.37f)
                verticalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(137.37f)
                lineToRelative(70.8f, 67.8f)
                arcTo(3.93f, 3.93f, 0f, false, true, 203.67f, 209.53f)
                close()
            }
        }.build()
        return _HourglassSimpleMedium!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassSimpleMedium: ImageVector? = null
