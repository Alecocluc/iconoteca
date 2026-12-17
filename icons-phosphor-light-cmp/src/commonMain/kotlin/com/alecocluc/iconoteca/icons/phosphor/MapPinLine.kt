package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.MapPinLine: ImageVector
    get() {
        if (_MapPinLine != null) {
            return _MapPinLine!!
        }
        _MapPinLine = ImageVector.Builder(
            name = "MapPinLine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 226f)
                horizontalLineTo(145.22f)
                arcToRelative(266.37f, 266.37f, 0f, false, false, 27.31f, -27.06f)
                curveToRelative(27.13f, -31.2f, 41.47f, -64f, 41.47f, -94.94f)
                arcToRelative(86f, 86f, 0f, false, false, -172f, 0f)
                curveToRelative(0f, 30.91f, 14.34f, 63.74f, 41.47f, 94.94f)
                arcTo(266.37f, 266.37f, 0f, false, false, 110.78f, 226f)
                horizontalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(200f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(54f, 104f)
                arcToRelative(74f, 74f, 0f, false, true, 148f, 0f)
                curveToRelative(0f, 59.62f, -59f, 108.93f, -74f, 120.51f)
                curveTo(113f, 212.93f, 54f, 163.62f, 54f, 104f)
                close()
                moveToRelative(112f, 0f)
                arcToRelative(38f, 38f, 0f, true, false, -38f, 38f)
                arcTo(38f, 38f, 0f, false, false, 166f, 104f)
                close()
                moveToRelative(-64f, 0f)
                arcToRelative(26f, 26f, 0f, true, true, 26f, 26f)
                arcTo(26f, 26f, 0f, false, true, 102f, 104f)
                close()
            }
        }.build()
        return _MapPinLine!!
    }

@Suppress("ObjectPropertyName")
private var _MapPinLine: ImageVector? = null
