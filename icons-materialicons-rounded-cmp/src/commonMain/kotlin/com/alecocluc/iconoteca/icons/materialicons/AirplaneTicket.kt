package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.AirplaneTicket: ImageVector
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
                moveToRelative(-2.46f, 9.3f)
                lineToRelative(-8.49f, 2.26f)
                arcToRelative(0.499f, 0.499f, 0f, false, true, -0.56f, -0.23f)
                lineToRelative(-1.12f, -1.95f)
                curveToRelative(-0.18f, -0.3f, -0.01f, -0.69f, 0.32f, -0.78f)
                curveToRelative(0.16f, -0.04f, 0.34f, -0.01f, 0.47f, 0.1f)
                lineToRelative(1.05f, 0.82f)
                lineToRelative(2.39f, -0.64f)
                lineTo(9.9f, 9.6f)
                arcToRelative(0.788f, 0.788f, 0f, false, true, 0.47f, -1.15f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 0.74f, 0.18f)
                lineToRelative(3.69f, 3.44f)
                lineToRelative(2.44f, -0.65f)
                arcToRelative(0.967f, 0.967f, 0f, false, true, 1.18f, 0.68f)
                arcToRelative(0.994f, 0.994f, 0f, false, true, -0.69f, 1.2f)
                close()
            }
        }.build()
        return _AirplaneTicket!!
    }

@Suppress("ObjectPropertyName")
private var _AirplaneTicket: ImageVector? = null
