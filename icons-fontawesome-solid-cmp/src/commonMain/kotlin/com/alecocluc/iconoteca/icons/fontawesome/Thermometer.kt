package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Thermometer: ImageVector
    get() {
        if (_Thermometer != null) {
            return _Thermometer!!
        }
        _Thermometer = ImageVector.Builder(
            name = "Thermometer",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 382.1f)
                lineToRelative(0f, -88.8f)
                curveToRelative(0f, -14.9f, 5.9f, -29.1f, 16.4f, -39.6f)
                lineToRelative(21.7f, -21.7f)
                lineToRelative(41f, 41f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(-41f, -41f)
                lineToRelative(46.1f, -46.1f)
                lineToRelative(41f, 41f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(-41f, -41f)
                lineToRelative(46.1f, -46.1f)
                lineToRelative(41f, 41f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(-41f, -41f)
                lineToRelative(7.8f, -7.8f)
                curveToRelative(19.4f, -19.4f, 45.6f, -30.2f, 73f, -30.2f)
                curveToRelative(57f, 0f, 103.2f, 46.2f, 103.2f, 103.2f)
                curveToRelative(0f, 27.4f, -10.9f, 53.6f, -30.2f, 73f)
                lineTo(258.3f, 399.6f)
                curveToRelative(-10.5f, 10.5f, -24.7f, 16.4f, -39.6f, 16.4f)
                lineToRelative(-88.8f, 0f)
                lineToRelative(-89f, 89f)
                curveToRelative(-9.4f, 9.4f, -24.6f, 9.4f, -33.9f, 0f)
                reflectiveCurveTo(-2.3f, 480.4f, 7f, 471f)
                lineToRelative(89f, -89f)
                close()
            }
        }.build()
        return _Thermometer!!
    }

@Suppress("ObjectPropertyName")
private var _Thermometer: ImageVector? = null
