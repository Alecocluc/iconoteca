package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PowerOff: ImageVector
    get() {
        if (_PowerOff != null) {
            return _PowerOff!!
        }
        _PowerOff = ImageVector.Builder(
            name = "PowerOff",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288f, 0f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveTo(224f, -17.7f, 224f, 0f)
                lineToRelative(0f, 256f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineTo(288f, 0f)
                close()
                moveTo(146.3f, 98.4f)
                curveToRelative(14.5f, -10.1f, 18f, -30.1f, 7.9f, -44.6f)
                reflectiveCurveToRelative(-30.1f, -18f, -44.6f, -7.9f)
                curveTo(43.4f, 92.1f, 0f, 169f, 0f, 256f)
                curveTo(0f, 397.4f, 114.6f, 512f, 256f, 512f)
                reflectiveCurveTo(512f, 397.4f, 512f, 256f)
                curveToRelative(0f, -87f, -43.4f, -163.9f, -109.7f, -210.1f)
                curveToRelative(-14.5f, -10.1f, -34.4f, -6.6f, -44.6f, 7.9f)
                reflectiveCurveToRelative(-6.6f, 34.4f, 7.9f, 44.6f)
                curveToRelative(49.8f, 34.8f, 82.3f, 92.4f, 82.3f, 157.6f)
                curveToRelative(0f, 106f, -86f, 192f, -192f, 192f)
                reflectiveCurveTo(64f, 362f, 64f, 256f)
                curveToRelative(0f, -65.2f, 32.5f, -122.9f, 82.3f, -157.6f)
                close()
            }
        }.build()
        return _PowerOff!!
    }

@Suppress("ObjectPropertyName")
private var _PowerOff: ImageVector? = null
