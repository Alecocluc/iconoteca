package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Medal: ImageVector
    get() {
        if (_Medal != null) {
            return _Medal!!
        }
        _Medal = ImageVector.Builder(
            name = "Medal",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224.3f, 128f)
                lineTo(139.7f, -12.9f)
                curveToRelative(-6.5f, -10.8f, -20.1f, -14.7f, -31.3f, -9.1f)
                lineTo(21.8f, 21.3f)
                curveTo(9.9f, 27.2f, 5.1f, 41.6f, 11f, 53.5f)
                lineTo(80.6f, 192.6f)
                curveToRelative(-30.1f, 33.9f, -48.3f, 78.5f, -48.3f, 127.4f)
                curveToRelative(0f, 106f, 86f, 192f, 192f, 192f)
                reflectiveCurveToRelative(192f, -86f, 192f, -192f)
                curveToRelative(0f, -48.9f, -18.3f, -93.5f, -48.3f, -127.4f)
                lineTo(437.6f, 53.5f)
                curveToRelative(5.9f, -11.9f, 1.1f, -26.3f, -10.7f, -32.2f)
                lineTo(340.2f, -22.1f)
                curveToRelative(-11.2f, -5.6f, -24.9f, -1.6f, -31.3f, 9.1f)
                lineTo(224.3f, 128f)
                close()
                moveToRelative(30.8f, 142.5f)
                curveToRelative(1.4f, 2.8f, 4f, 4.7f, 7f, 5.1f)
                lineToRelative(50.1f, 7.3f)
                curveToRelative(7.7f, 1.1f, 10.7f, 10.5f, 5.2f, 16f)
                lineToRelative(-36.3f, 35.4f)
                curveToRelative(-2.2f, 2.2f, -3.2f, 5.2f, -2.7f, 8.3f)
                lineToRelative(8.6f, 49.9f)
                curveToRelative(1.3f, 7.6f, -6.7f, 13.5f, -13.6f, 9.9f)
                lineToRelative(-44.8f, -23.6f)
                curveToRelative(-2.7f, -1.4f, -6f, -1.4f, -8.7f, 0f)
                lineToRelative(-44.8f, 23.6f)
                curveToRelative(-6.9f, 3.6f, -14.9f, -2.2f, -13.6f, -9.9f)
                lineToRelative(8.6f, -49.9f)
                curveToRelative(0.5f, -3f, -0.5f, -6.1f, -2.7f, -8.3f)
                lineToRelative(-36.3f, -35.4f)
                curveToRelative(-5.6f, -5.4f, -2.5f, -14.8f, 5.2f, -16f)
                lineToRelative(50.1f, -7.3f)
                curveToRelative(3f, -0.4f, 5.7f, -2.4f, 7f, -5.1f)
                lineToRelative(22.4f, -45.4f)
                curveToRelative(3.4f, -7f, 13.3f, -7f, 16.8f, 0f)
                lineToRelative(22.4f, 45.4f)
                close()
            }
        }.build()
        return _Medal!!
    }

@Suppress("ObjectPropertyName")
private var _Medal: ImageVector? = null
