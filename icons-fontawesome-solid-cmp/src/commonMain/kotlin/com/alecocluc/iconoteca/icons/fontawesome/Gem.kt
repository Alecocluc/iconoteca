package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Gem: ImageVector
    get() {
        if (_Gem != null) {
            return _Gem!!
        }
        _Gem = ImageVector.Builder(
            name = "Gem",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(116.7f, 33.8f)
                curveToRelative(4.5f, -6.1f, 11.7f, -9.8f, 19.3f, -9.8f)
                lineToRelative(240f, 0f)
                curveToRelative(7.6f, 0f, 14.8f, 3.6f, 19.3f, 9.8f)
                lineToRelative(112f, 152f)
                curveToRelative(6.8f, 9.2f, 6.1f, 21.9f, -1.5f, 30.4f)
                lineToRelative(-232f, 256f)
                curveToRelative(-4.5f, 5f, -11f, 7.9f, -17.8f, 7.9f)
                reflectiveCurveToRelative(-13.2f, -2.9f, -17.8f, -7.9f)
                lineToRelative(-232f, -256f)
                curveToRelative(-7.7f, -8.5f, -8.3f, -21.2f, -1.5f, -30.4f)
                lineToRelative(112f, -152f)
                close()
                moveToRelative(38.5f, 39.8f)
                curveToRelative(-3.3f, 2.5f, -4.2f, 7f, -2.1f, 10.5f)
                lineTo(210.5f, 179.8f)
                lineTo(63.3f, 192f)
                curveToRelative(-4.1f, 0.3f, -7.3f, 3.8f, -7.3f, 8f)
                reflectiveCurveToRelative(3.2f, 7.6f, 7.3f, 8f)
                lineToRelative(192f, 16f)
                curveToRelative(0.4f, 0f, 0.9f, 0f, 1.3f, 0f)
                lineToRelative(192f, -16f)
                curveToRelative(4.1f, -0.3f, 7.3f, -3.8f, 7.3f, -8f)
                reflectiveCurveToRelative(-3.2f, -7.6f, -7.3f, -8f)
                lineToRelative(-147.2f, -12.3f)
                lineToRelative(57.4f, -95.6f)
                curveToRelative(2.1f, -3.5f, 1.2f, -8.1f, -2.1f, -10.5f)
                reflectiveCurveToRelative(-7.9f, -2f, -10.7f, 1f)
                lineTo(256f, 172.2f)
                lineTo(165.9f, 74.6f)
                curveToRelative(-2.8f, -3f, -7.4f, -3.4f, -10.7f, -1f)
                close()
            }
        }.build()
        return _Gem!!
    }

@Suppress("ObjectPropertyName")
private var _Gem: ImageVector? = null
