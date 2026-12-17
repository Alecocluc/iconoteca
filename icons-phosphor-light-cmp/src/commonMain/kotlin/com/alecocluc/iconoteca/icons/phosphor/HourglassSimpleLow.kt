package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.HourglassSimpleLow: ImageVector
    get() {
        if (_HourglassSimpleLow != null) {
            return _HourglassSimpleLow!!
        }
        _HourglassSimpleLow = ImageVector.Builder(
            name = "HourglassSimpleLow",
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
                moveTo(54.56f, 49.38f)
                arcTo(2f, 2f, 0f, false, true, 56f, 46f)
                horizontalLineTo(200f)
                arcToRelative(2f, 2f, 0f, false, true, 1.45f, 3.38f)
                lineTo(128f, 119.69f)
                close()
                moveTo(128f, 136.31f)
                lineTo(163.19f, 170f)
                horizontalLineTo(92.81f)
                close()
                moveToRelative(73.84f, 72.46f)
                arcTo(1.91f, 1.91f, 0f, false, true, 200f, 210f)
                horizontalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, -1.45f, -3.38f)
                lineTo(80.28f, 182f)
                horizontalLineToRelative(95.44f)
                lineToRelative(25.72f, 24.62f)
                arcTo(1.91f, 1.91f, 0f, false, true, 201.84f, 208.77f)
                close()
            }
        }.build()
        return _HourglassSimpleLow!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassSimpleLow: ImageVector? = null
