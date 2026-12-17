package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Burst: ImageVector
    get() {
        if (_Burst != null) {
            return _Burst!!
        }
        _Burst = ImageVector.Builder(
            name = "Burst",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(37.6f, 4.2f)
                curveTo(28f, -2.3f, 15.2f, -1.1f, 7f, 7f)
                reflectiveCurveTo(-2.3f, 28f, 4.2f, 37.6f)
                lineToRelative(112f, 163.3f)
                lineToRelative(-99.6f, 32.3f)
                curveTo(6.7f, 236.4f, 0f, 245.6f, 0f, 256f)
                reflectiveCurveToRelative(6.7f, 19.6f, 16.6f, 22.8f)
                lineToRelative(103.1f, 33.4f)
                lineToRelative(-52.9f, 100.6f)
                curveToRelative(-4.9f, 9.3f, -3.2f, 20.7f, 4.3f, 28.1f)
                reflectiveCurveToRelative(18.8f, 9.2f, 28.1f, 4.3f)
                lineToRelative(100.6f, -52.9f)
                lineToRelative(33.4f, 103.1f)
                curveToRelative(3.2f, 9.9f, 12.4f, 16.6f, 22.8f, 16.6f)
                reflectiveCurveToRelative(19.6f, -6.7f, 22.8f, -16.6f)
                lineToRelative(33.4f, -103.1f)
                lineToRelative(100.6f, 52.9f)
                curveToRelative(9.3f, 4.9f, 20.7f, 3.2f, 28.1f, -4.3f)
                reflectiveCurveToRelative(9.2f, -18.8f, 4.3f, -28.1f)
                lineToRelative(-52.9f, -100.6f)
                lineToRelative(103.1f, -33.4f)
                curveToRelative(9.9f, -3.2f, 16.6f, -12.4f, 16.6f, -22.8f)
                reflectiveCurveToRelative(-6.7f, -19.6f, -16.6f, -22.8f)
                lineToRelative(-106.5f, -34.5f)
                lineToRelative(25.7f, -70.4f)
                curveToRelative(3.2f, -8.8f, 1f, -18.6f, -5.6f, -25.2f)
                reflectiveCurveToRelative(-16.4f, -8.8f, -25.2f, -5.6f)
                lineToRelative(-70.4f, 25.7f)
                lineToRelative(-34.5f, -106.5f)
                curveTo(275.6f, 6.7f, 266.4f, 0f, 256f, 0f)
                reflectiveCurveToRelative(-19.6f, 6.7f, -22.8f, 16.6f)
                lineTo(200.9f, 116.2f)
                lineTo(37.6f, 4.2f)
                close()
            }
        }.build()
        return _Burst!!
    }

@Suppress("ObjectPropertyName")
private var _Burst: ImageVector? = null
