package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FutbolBall: ImageVector
    get() {
        if (_FutbolBall != null) {
            return _FutbolBall!!
        }
        _FutbolBall = ImageVector.Builder(
            name = "FutbolBall",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(417.3f, 360.1f)
                lineToRelative(-71.6f, -4.8f)
                curveToRelative(-5.2f, -0.3f, -10.3f, 1.1f, -14.5f, 4.2f)
                reflectiveCurveToRelative(-7.2f, 7.4f, -8.4f, 12.5f)
                lineToRelative(-17.6f, 69.6f)
                curveTo(289.5f, 445.8f, 273f, 448f, 256f, 448f)
                reflectiveCurveToRelative(-33.5f, -2.2f, -49.2f, -6.4f)
                lineTo(189.2f, 372f)
                curveToRelative(-1.3f, -5f, -4.3f, -9.4f, -8.4f, -12.5f)
                reflectiveCurveToRelative(-9.3f, -4.5f, -14.5f, -4.2f)
                lineToRelative(-71.6f, 4.8f)
                curveToRelative(-17.6f, -27.2f, -28.5f, -59.2f, -30.4f, -93.6f)
                lineTo(125f, 228.3f)
                curveToRelative(4.4f, -2.8f, 7.6f, -7f, 9.2f, -11.9f)
                reflectiveCurveToRelative(1.4f, -10.2f, -0.5f, -15f)
                lineToRelative(-26.7f, -66.6f)
                curveTo(128f, 109.2f, 155.3f, 89f, 186.7f, 76.9f)
                lineToRelative(55.2f, 46f)
                curveToRelative(4f, 3.3f, 9f, 5.1f, 14.1f, 5.1f)
                reflectiveCurveToRelative(10.2f, -1.8f, 14.1f, -5.1f)
                lineToRelative(55.2f, -46f)
                curveToRelative(31.3f, 12.1f, 58.7f, 32.3f, 79.6f, 57.9f)
                lineToRelative(-26.7f, 66.6f)
                curveToRelative(-1.9f, 4.8f, -2.1f, 10.1f, -0.5f, 15f)
                reflectiveCurveToRelative(4.9f, 9.1f, 9.2f, 11.9f)
                lineToRelative(60.7f, 38.2f)
                curveToRelative(-1.9f, 34.4f, -12.8f, 66.4f, -30.4f, 93.6f)
                close()
                moveTo(256f, 512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, -512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, 512f)
                close()
                moveToRelative(14.1f, -325.7f)
                curveToRelative(-8.4f, -6.1f, -19.8f, -6.1f, -28.2f, 0f)
                lineTo(194f, 221f)
                curveToRelative(-8.4f, 6.1f, -11.9f, 16.9f, -8.7f, 26.8f)
                lineToRelative(18.3f, 56.3f)
                curveToRelative(3.2f, 9.9f, 12.4f, 16.6f, 22.8f, 16.6f)
                lineToRelative(59.2f, 0f)
                curveToRelative(10.4f, 0f, 19.6f, -6.7f, 22.8f, -16.6f)
                lineToRelative(18.3f, -56.3f)
                curveToRelative(3.2f, -9.9f, -0.3f, -20.7f, -8.7f, -26.8f)
                lineToRelative(-47.9f, -34.8f)
                close()
            }
        }.build()
        return _FutbolBall!!
    }

@Suppress("ObjectPropertyName")
private var _FutbolBall: ImageVector? = null
