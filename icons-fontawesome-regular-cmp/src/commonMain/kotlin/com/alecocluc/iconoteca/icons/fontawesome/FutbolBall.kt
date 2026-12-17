package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.FutbolBall: ImageVector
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
                moveTo(387f, 228.3f)
                curveToRelative(-4.4f, -2.8f, -7.6f, -7f, -9.2f, -11.9f)
                reflectiveCurveToRelative(-1.4f, -10.2f, 0.5f, -15f)
                lineTo(411.6f, 118f)
                curveToRelative(-19.9f, -22.4f, -44.6f, -40.5f, -72.4f, -52.7f)
                lineToRelative(-69.1f, 57.6f)
                curveToRelative(-4f, 3.3f, -9f, 5.1f, -14.1f, 5.1f)
                reflectiveCurveToRelative(-10.2f, -1.8f, -14.1f, -5.1f)
                lineTo(172.8f, 65.3f)
                curveToRelative(-27.8f, 12.2f, -52.5f, 30.3f, -72.4f, 52.7f)
                lineToRelative(33.4f, 83.4f)
                curveToRelative(1.9f, 4.8f, 2.1f, 10.1f, 0.5f, 15f)
                reflectiveCurveToRelative(-4.9f, 9.1f, -9.2f, 11.9f)
                lineTo(49f, 276.2f)
                curveToRelative(3f, 30.9f, 12.7f, 59.7f, 27.6f, 85.2f)
                lineToRelative(89.7f, -6f)
                curveToRelative(5.2f, -0.3f, 10.3f, 1.1f, 14.5f, 4.2f)
                reflectiveCurveToRelative(7.2f, 7.4f, 8.4f, 12.5f)
                lineToRelative(22f, 87.2f)
                curveToRelative(14.4f, 3.2f, 29.4f, 4.8f, 44.8f, 4.8f)
                reflectiveCurveToRelative(30.3f, -1.7f, 44.8f, -4.8f)
                lineToRelative(22f, -87.2f)
                curveToRelative(1.3f, -5f, 4.2f, -9.4f, 8.4f, -12.5f)
                reflectiveCurveToRelative(9.3f, -4.5f, 14.5f, -4.2f)
                lineToRelative(89.7f, 6f)
                curveToRelative(15f, -25.4f, 24.7f, -54.3f, 27.6f, -85.1f)
                lineTo(387f, 228.3f)
                close()
                moveTo(256f, 0f)
                arcToRelative(256f, 256f, 0f, true, true, 0f, 512f)
                arcToRelative(256f, 256f, 0f, true, true, 0f, -512f)
                close()
                moveToRelative(62f, 221f)
                curveToRelative(8.4f, 6.1f, 11.9f, 16.9f, 8.7f, 26.8f)
                lineToRelative(-18.3f, 56.3f)
                curveToRelative(-3.2f, 9.9f, -12.4f, 16.6f, -22.8f, 16.6f)
                lineToRelative(-59.2f, 0f)
                curveToRelative(-10.4f, 0f, -19.6f, -6.7f, -22.8f, -16.6f)
                lineToRelative(-18.3f, -56.3f)
                curveToRelative(-3.2f, -9.9f, 0.3f, -20.7f, 8.7f, -26.8f)
                lineToRelative(47.9f, -34.8f)
                curveToRelative(8.4f, -6.1f, 19.8f, -6.1f, 28.2f, 0f)
                lineTo(318f, 221f)
                close()
            }
        }.build()
        return _FutbolBall!!
    }

@Suppress("ObjectPropertyName")
private var _FutbolBall: ImageVector? = null
