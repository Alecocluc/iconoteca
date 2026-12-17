package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TemperatureThreeQuarters: ImageVector
    get() {
        if (_TemperatureThreeQuarters != null) {
            return _TemperatureThreeQuarters!!
        }
        _TemperatureThreeQuarters = ImageVector.Builder(
            name = "TemperatureThreeQuarters",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 0f)
                curveTo(107f, 0f, 64f, 43f, 64f, 96f)
                lineToRelative(0f, 164.7f)
                curveTo(34.5f, 287f, 16f, 325.4f, 16f, 368f)
                curveTo(16f, 447.5f, 80.5f, 512f, 160f, 512f)
                reflectiveCurveToRelative(144f, -64.5f, 144f, -144f)
                curveToRelative(0f, -42.6f, -18.5f, -81f, -48f, -107.3f)
                lineTo(256f, 96f)
                curveToRelative(0f, -53f, -43f, -96f, -96f, -96f)
                close()
                moveToRelative(64f, 368f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                reflectiveCurveToRelative(-64f, -28.7f, -64f, -64f)
                curveToRelative(0f, -26.9f, 16.5f, -49.9f, 40f, -59.3f)
                lineTo(136f, 152f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 156.7f)
                curveToRelative(23.5f, 9.5f, 40f, 32.5f, 40f, 59.3f)
                close()
            }
        }.build()
        return _TemperatureThreeQuarters!!
    }

@Suppress("ObjectPropertyName")
private var _TemperatureThreeQuarters: ImageVector? = null
