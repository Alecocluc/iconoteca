package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Broom: ImageVector
    get() {
        if (_Broom != null) {
            return _Broom!!
        }
        _Broom = ImageVector.Builder(
            name = "Broom",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(566.6f, 54.6f)
                curveToRelative(12.5f, -12.5f, 12.5f, -32.8f, 0f, -45.3f)
                reflectiveCurveToRelative(-32.8f, -12.5f, -45.3f, 0f)
                lineToRelative(-192f, 192f)
                lineToRelative(-34.7f, -34.7f)
                curveToRelative(-4.2f, -4.2f, -10f, -6.6f, -16f, -6.6f)
                curveToRelative(-12.5f, 0f, -22.6f, 10.1f, -22.6f, 22.6f)
                lineToRelative(0f, 29.1f)
                lineToRelative(108.3f, 108.3f)
                lineToRelative(29.1f, 0f)
                curveToRelative(12.5f, 0f, 22.6f, -10.1f, 22.6f, -22.6f)
                curveToRelative(0f, -6f, -2.4f, -11.8f, -6.6f, -16f)
                lineToRelative(-34.7f, -34.7f)
                lineToRelative(192f, -192f)
                close()
                moveTo(341.1f, 353.4f)
                lineTo(222.6f, 234.9f)
                curveToRelative(-42.7f, -3.7f, -85.2f, 11.7f, -115.8f, 42.3f)
                lineToRelative(-8f, 8f)
                curveToRelative(-22.3f, 22.3f, -34.8f, 52.5f, -34.8f, 84f)
                curveToRelative(0f, 6.8f, 7.1f, 11.2f, 13.2f, 8.2f)
                lineToRelative(51.1f, -25.5f)
                curveToRelative(5f, -2.5f, 9.5f, 4.1f, 5.4f, 7.9f)
                lineTo(7.3f, 473.4f)
                curveTo(2.7f, 477.6f, 0f, 483.6f, 0f, 489.9f)
                curveTo(0f, 502.1f, 9.9f, 512f, 22.1f, 512f)
                lineToRelative(173.3f, 0f)
                curveToRelative(38.8f, 0f, 75.9f, -15.4f, 103.4f, -42.8f)
                curveToRelative(30.6f, -30.6f, 45.9f, -73.1f, 42.3f, -115.8f)
                close()
            }
        }.build()
        return _Broom!!
    }

@Suppress("ObjectPropertyName")
private var _Broom: ImageVector? = null
