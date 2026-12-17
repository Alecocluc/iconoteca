package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.AirplaneInFlight: ImageVector
    get() {
        if (_AirplaneInFlight != null) {
            return _AirplaneInFlight!!
        }
        _AirplaneInFlight = ImageVector.Builder(
            name = "AirplaneInFlight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222f, 216f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(216f)
                arcTo(6f, 6f, 0f, false, true, 222f, 216f)
                close()
                moveToRelative(24f, -80f)
                verticalLineToRelative(24f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(61.07f)
                arcToRelative(37.77f, 37.77f, 0f, false, true, -36.4f, -27.08f)
                lineTo(10.6f, 92f)
                arcTo(14f, 14f, 0f, false, true, 24f, 74f)
                horizontalLineToRelative(8f)
                arcToRelative(6f, 6f, 0f, false, true, 4.24f, 1.76f)
                lineTo(58.49f, 98f)
                horizontalLineToRelative(26.1f)
                lineTo(74.73f, 68.43f)
                arcTo(14f, 14f, 0f, false, true, 88f, 50f)
                horizontalLineToRelative(8f)
                arcToRelative(6f, 6f, 0f, false, true, 4.25f, 1.76f)
                lineTo(146.49f, 98f)
                horizontalLineTo(208f)
                arcTo(38f, 38f, 0f, false, true, 246f, 136f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(26f, 26f, 0f, false, false, -26f, -26f)
                horizontalLineTo(144f)
                arcToRelative(6f, 6f, 0f, false, true, -4.24f, -1.76f)
                lineTo(93.52f, 62f)
                horizontalLineTo(88f)
                arcToRelative(2f, 2f, 0f, false, false, -1.9f, 2.63f)
                lineTo(98.6f, 102.1f)
                arcToRelative(6f, 6f, 0f, false, true, -5.69f, 7.9f)
                horizontalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, true, -4.24f, -1.76f)
                lineTo(29.52f, 86f)
                horizontalLineTo(24f)
                arcToRelative(1.93f, 1.93f, 0f, false, false, -1.6f, 0.81f)
                arcToRelative(1.91f, 1.91f, 0f, false, false, -0.31f, 1.76f)
                lineToRelative(14.06f, 46.9f)
                arcTo(25.86f, 25.86f, 0f, false, false, 61.07f, 154f)
                horizontalLineTo(234f)
                close()
            }
        }.build()
        return _AirplaneInFlight!!
    }

@Suppress("ObjectPropertyName")
private var _AirplaneInFlight: ImageVector? = null
