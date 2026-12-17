package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.HourglassSimpleHigh: ImageVector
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
                moveTo(209.8f, 198f)
                lineToRelative(-73.12f, -70f)
                lineTo(209.8f, 58f)
                lineToRelative(0.09f, -0.09f)
                arcTo(14f, 14f, 0f, false, false, 200f, 34f)
                horizontalLineTo(56f)
                arcToRelative(14f, 14f, 0f, false, false, -9.9f, 23.9f)
                lineToRelative(0.09f, 0.09f)
                lineToRelative(73.12f, 70f)
                lineTo(46.2f, 198f)
                lineToRelative(-0.09f, 0.09f)
                arcTo(14f, 14f, 0f, false, false, 56f, 222f)
                horizontalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 9.9f, -23.9f)
                close()
                moveTo(84.45f, 78f)
                horizontalLineToRelative(87.1f)
                lineTo(128f, 119.69f)
                close()
                moveTo(54.16f, 47.23f)
                arcTo(1.91f, 1.91f, 0f, false, true, 56f, 46f)
                horizontalLineTo(200f)
                arcToRelative(2f, 2f, 0f, false, true, 1.45f, 3.38f)
                lineTo(184.08f, 66f)
                horizontalLineTo(71.92f)
                lineTo(54.56f, 49.38f)
                arcTo(1.91f, 1.91f, 0f, false, true, 54.16f, 47.23f)
                close()
                moveTo(201.84f, 208.77f)
                arcTo(1.91f, 1.91f, 0f, false, true, 200f, 210f)
                horizontalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, -1.45f, -3.38f)
                lineTo(128f, 136.31f)
                lineToRelative(73.44f, 70.31f)
                arcTo(1.91f, 1.91f, 0f, false, true, 201.84f, 208.77f)
                close()
            }
        }.build()
        return _HourglassSimpleHigh!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassSimpleHigh: ImageVector? = null
