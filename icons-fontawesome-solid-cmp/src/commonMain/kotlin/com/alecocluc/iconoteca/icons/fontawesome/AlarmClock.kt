package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.AlarmClock: ImageVector
    get() {
        if (_AlarmClock != null) {
            return _AlarmClock!!
        }
        _AlarmClock = ImageVector.Builder(
            name = "AlarmClock",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(504.4f, 132.5f)
                curveToRelative(-4.5f, 10.5f, -18.4f, 9.8f, -24.9f, 0.4f)
                curveToRelative(-27.8f, -40f, -66.1f, -72.2f, -111f, -92.6f)
                curveToRelative(-10.4f, -4.7f, -13.7f, -18.3f, -4.1f, -24.6f)
                curveToRelative(15f, -9.9f, 33f, -15.7f, 52.3f, -15.7f)
                curveToRelative(52.6f, 0f, 95.2f, 42.6f, 95.2f, 95.2f)
                curveToRelative(0f, 13.2f, -2.7f, 25.8f, -7.6f, 37.3f)
                close()
                moveToRelative(-471.9f, 0.4f)
                curveToRelative(-6.5f, 9.4f, -20.5f, 10.1f, -24.9f, -0.4f)
                curveToRelative(-4.9f, -11.5f, -7.6f, -24.1f, -7.6f, -37.3f)
                curveToRelative(0f, -52.6f, 42.6f, -95.2f, 95.2f, -95.2f)
                curveToRelative(19.3f, 0f, 37.3f, 5.8f, 52.3f, 15.7f)
                curveToRelative(9.6f, 6.3f, 6.3f, 19.9f, -4.1f, 24.6f)
                curveToRelative(-44.8f, 20.4f, -83.1f, 52.6f, -111f, 92.6f)
                close()
                moveTo(390.2f, 467.4f)
                curveTo(352.8f, 495.4f, 306.3f, 512f, 256f, 512f)
                reflectiveCurveToRelative(-96.8f, -16.6f, -134.1f, -44.6f)
                lineTo(86.6f, 502.6f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.3f, 0f)
                reflectiveCurveToRelative(-12.5f, -32.8f, 0f, -45.3f)
                lineToRelative(35.2f, -35.2f)
                curveTo(48.6f, 384.8f, 32f, 338.3f, 32f, 288f)
                curveTo(32f, 164.3f, 132.3f, 64f, 256f, 64f)
                reflectiveCurveTo(480f, 164.3f, 480f, 288f)
                curveToRelative(0f, 50.3f, -16.6f, 96.8f, -44.6f, 134.2f)
                lineToRelative(35.2f, 35.2f)
                curveToRelative(12.5f, 12.5f, 12.5f, 32.8f, 0f, 45.3f)
                reflectiveCurveToRelative(-32.8f, 12.5f, -45.3f, 0f)
                lineToRelative(-35.2f, -35.2f)
                close()
                moveTo(280f, 184f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 104f)
                curveToRelative(0f, 6.4f, 2.5f, 12.5f, 7f, 17f)
                lineToRelative(56f, 56f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(-49f, -49f)
                lineToRelative(0f, -94.1f)
                close()
            }
        }.build()
        return _AlarmClock!!
    }

@Suppress("ObjectPropertyName")
private var _AlarmClock: ImageVector? = null
