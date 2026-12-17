package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.AirplaneTicket: ImageVector
    get() {
        if (_AirplaneTicket != null) {
            return _AirplaneTicket!!
        }
        _AirplaneTicket = ImageVector.Builder(
            name = "AirplaneTicket",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(4.01f, 8.54f)
                curveTo(5.2f, 9.23f, 6f, 10.52f, 6f, 12f)
                curveToRelative(0f, 1.47f, -0.81f, 2.77f, -2f, 3.46f)
                verticalLineTo(18f)
                horizontalLineToRelative(16f)
                verticalLineTo(6f)
                horizontalLineTo(4f)
                lineToRelative(0.01f, 2.54f)
                close()
                moveToRelative(4.13f, 3.99f)
                lineToRelative(1.26f, 0.99f)
                lineToRelative(2.39f, -0.64f)
                lineToRelative(-2.4f, -4.16f)
                lineToRelative(1.4f, -0.38f)
                lineToRelative(4.01f, 3.74f)
                lineToRelative(2.44f, -0.65f)
                arcToRelative(0.967f, 0.967f, 0f, false, true, 1.18f, 0.68f)
                arcToRelative(0.988f, 0.988f, 0f, false, true, -0.69f, 1.19f)
                lineToRelative(-8.86f, 2.36f)
                lineToRelative(-1.66f, -2.88f)
                lineToRelative(0.93f, -0.25f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.19f, 4f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -1.99f, 0.9f, -1.99f, 2f)
                verticalLineToRelative(4f)
                curveToRelative(1.1f, 0f, 1.99f, 0.9f, 1.99f, 2f)
                reflectiveCurveToRelative(-0.89f, 2f, -2f, 2f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.81f, -2f, -1.81f, -2f)
                close()
                moveTo(20f, 18f)
                horizontalLineTo(4f)
                verticalLineToRelative(-2.54f)
                curveToRelative(1.19f, -0.69f, 2f, -1.99f, 2f, -3.46f)
                curveToRelative(0f, -1.48f, -0.8f, -2.77f, -1.99f, -3.46f)
                lineTo(4f, 6f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(12f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.73f, 13.3f)
                curveToRelative(0.52f, -0.15f, 0.82f, -0.68f, 0.69f, -1.19f)
                arcToRelative(0.967f, 0.967f, 0f, false, false, -1.18f, -0.68f)
                lineToRelative(-2.44f, 0.65f)
                lineToRelative(-4.01f, -3.74f)
                lineToRelative(-1.4f, 0.38f)
                lineToRelative(2.4f, 4.16f)
                lineToRelative(-2.39f, 0.64f)
                lineToRelative(-1.26f, -0.99f)
                lineToRelative(-0.93f, 0.25f)
                lineToRelative(1.66f, 2.88f)
                lineToRelative(8.86f, -2.36f)
                close()
            }
        }.build()
        return _AirplaneTicket!!
    }

@Suppress("ObjectPropertyName")
private var _AirplaneTicket: ImageVector? = null
