package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CarSide: ImageVector
    get() {
        if (_CarSide != null) {
            return _CarSide!!
        }
        _CarSide = ImageVector.Builder(
            name = "CarSide",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(147f, 106.7f)
                lineToRelative(-29.8f, 85.3f)
                lineToRelative(122.9f, 0f)
                lineToRelative(0f, -96f)
                lineToRelative(-77.9f, 0f)
                curveToRelative(-6.8f, 0f, -12.9f, 4.3f, -15.1f, 10.7f)
                close()
                moveTo(48.6f, 193.9f)
                lineTo(86.5f, 85.6f)
                curveTo(97.8f, 53.5f, 128.1f, 32f, 162.1f, 32f)
                lineTo(360f, 32f)
                curveToRelative(25.2f, 0f, 48.9f, 11.9f, 64f, 32f)
                lineToRelative(96.2f, 128.3f)
                curveTo(587.1f, 196.5f, 640f, 252.1f, 640f, 320f)
                lineToRelative(0f, 16f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineToRelative(-16.4f, 0f)
                curveToRelative(-4f, 44.9f, -41.7f, 80f, -87.6f, 80f)
                reflectiveCurveToRelative(-83.6f, -35.1f, -87.6f, -80f)
                lineToRelative(-144.7f, 0f)
                curveToRelative(-4f, 44.9f, -41.7f, 80f, -87.6f, 80f)
                reflectiveCurveToRelative(-83.6f, -35.1f, -87.6f, -80f)
                lineToRelative(-0.4f, 0f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(0f, -80f)
                curveToRelative(0f, -30.1f, 20.7f, -55.3f, 48.6f, -62.1f)
                close()
                moveTo(440f, 192f)
                lineToRelative(-67.2f, -89.6f)
                curveToRelative(-3f, -4f, -7.8f, -6.4f, -12.8f, -6.4f)
                lineToRelative(-72f, 0f)
                lineToRelative(0f, 96f)
                lineToRelative(152f, 0f)
                close()
                moveTo(152f, 432f)
                arcToRelative(40f, 40f, 0f, true, false, 0f, -80f)
                arcToRelative(40f, 40f, 0f, true, false, 0f, 80f)
                close()
                moveToRelative(360f, -40f)
                arcToRelative(40f, 40f, 0f, true, false, -80f, 0f)
                arcToRelative(40f, 40f, 0f, true, false, 80f, 0f)
                close()
            }
        }.build()
        return _CarSide!!
    }

@Suppress("ObjectPropertyName")
private var _CarSide: ImageVector? = null
