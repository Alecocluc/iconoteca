package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.EyeLowVision: ImageVector
    get() {
        if (_EyeLowVision != null) {
            return _EyeLowVision!!
        }
        _EyeLowVision = ImageVector.Builder(
            name = "EyeLowVision",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(41f, -24.9f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                reflectiveCurveTo(-2.3f, -0.3f, 7f, 9.1f)
                lineToRelative(528f, 528f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(-96.4f, -96.4f)
                curveToRelative(2.7f, -2.4f, 5.4f, -4.8f, 8f, -7.2f)
                curveToRelative(46.8f, -43.5f, 78.1f, -95.4f, 93f, -131.1f)
                curveToRelative(3.3f, -7.9f, 3.3f, -16.7f, 0f, -24.6f)
                curveToRelative(-14.9f, -35.7f, -46.2f, -87.7f, -93f, -131.1f)
                curveToRelative(-47.1f, -43.7f, -111.8f, -80.6f, -192.6f, -80.6f)
                curveToRelative(-56.8f, 0f, -105.6f, 18.2f, -146f, 44.2f)
                lineTo(41f, -24.9f)
                close()
                moveTo(204.5f, 138.7f)
                curveToRelative(23.5f, -16.8f, 52.4f, -26.7f, 83.5f, -26.7f)
                curveToRelative(79.5f, 0f, 144f, 64.5f, 144f, 144f)
                curveToRelative(0f, 31.1f, -9.9f, 59.9f, -26.7f, 83.5f)
                lineToRelative(-34.7f, -34.7f)
                curveToRelative(12.7f, -21.4f, 17f, -47.7f, 10.1f, -73.7f)
                curveToRelative(-13.7f, -51.2f, -66.4f, -81.6f, -117.6f, -67.9f)
                curveToRelative(-8.6f, 2.3f, -16.7f, 5.7f, -24f, 10f)
                lineToRelative(-34.7f, -34.7f)
                close()
                moveTo(88f, 157.9f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                reflectiveCurveToRelative(-9.4f, 24.6f, 0f, 33.9f)
                lineTo(328.2f, 466f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineTo(88f, 157.9f)
                close()
                moveTo(45.7f, 251.3f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                reflectiveCurveToRelative(-9.4f, 24.6f, 0f, 33.9f)
                lineTo(181.9f, 455.5f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineTo(45.7f, 251.3f)
                close()
            }
        }.build()
        return _EyeLowVision!!
    }

@Suppress("ObjectPropertyName")
private var _EyeLowVision: ImageVector? = null
