package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TemperatureArrowDown: ImageVector
    get() {
        if (_TemperatureArrowDown != null) {
            return _TemperatureArrowDown!!
        }
        _TemperatureArrowDown = ImageVector.Builder(
            name = "TemperatureArrowDown",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64.5f, 96f)
                curveToRelative(0f, -53f, 43f, -96f, 96f, -96f)
                reflectiveCurveToRelative(96f, 43f, 96f, 96f)
                lineToRelative(0f, 164.7f)
                curveToRelative(29.5f, 26.4f, 48f, 64.7f, 48f, 107.3f)
                curveToRelative(0f, 79.5f, -64.5f, 144f, -144f, 144f)
                reflectiveCurveToRelative(-144f, -64.5f, -144f, -144f)
                curveToRelative(0f, -42.6f, 18.5f, -81f, 48f, -107.3f)
                lineTo(64.5f, 96f)
                close()
                moveToRelative(96f, 336f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                curveToRelative(0f, -26.9f, -16.5f, -49.9f, -40f, -59.3f)
                lineToRelative(0f, -28.7f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 28.7f)
                curveToRelative(-23.5f, 9.5f, -40f, 32.5f, -40f, 59.3f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                close()
                moveTo(439.1f, 310.6f)
                curveToRelative(-6f, 6f, -14.1f, 9.4f, -22.6f, 9.4f)
                reflectiveCurveToRelative(-16.6f, -3.4f, -22.6f, -9.4f)
                lineToRelative(-64f, -64f)
                curveToRelative(-12.5f, -12.5f, -12.5f, -32.8f, 0f, -45.3f)
                reflectiveCurveToRelative(32.8f, -12.5f, 45.3f, 0f)
                lineToRelative(9.4f, 9.4f)
                lineToRelative(0f, -178.7f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 178.7f)
                lineToRelative(9.4f, -9.4f)
                curveToRelative(12.5f, -12.5f, 32.8f, -12.5f, 45.3f, 0f)
                reflectiveCurveToRelative(12.5f, 32.8f, 0f, 45.3f)
                lineToRelative(-64f, 64f)
                close()
            }
        }.build()
        return _TemperatureArrowDown!!
    }

@Suppress("ObjectPropertyName")
private var _TemperatureArrowDown: ImageVector? = null
