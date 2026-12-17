package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SortAlphaUpAlt: ImageVector
    get() {
        if (_SortAlphaUpAlt != null) {
            return _SortAlphaUpAlt!!
        }
        _SortAlphaUpAlt = ImageVector.Builder(
            name = "SortAlphaUpAlt",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(150.6f, 41.4f)
                curveToRelative(-12.5f, -12.5f, -32.8f, -12.5f, -45.3f, 0f)
                lineToRelative(-80f, 80f)
                curveToRelative(-12.5f, 12.5f, -12.5f, 32.8f, 0f, 45.3f)
                reflectiveCurveToRelative(32.8f, 12.5f, 45.3f, 0f)
                lineTo(96f, 141.3f)
                lineTo(96f, 448f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -306.7f)
                lineToRelative(25.4f, 25.4f)
                curveToRelative(12.5f, 12.5f, 32.8f, 12.5f, 45.3f, 0f)
                reflectiveCurveToRelative(12.5f, -32.8f, 0f, -45.3f)
                lineToRelative(-80f, -80f)
                close()
                moveTo(288f, 64f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(50.7f, 0f)
                lineToRelative(-73.4f, 73.4f)
                curveToRelative(-9.2f, 9.2f, -11.9f, 22.9f, -6.9f, 34.9f)
                reflectiveCurveTo(307.1f, 224f, 320f, 224f)
                lineToRelative(128f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-50.7f, 0f)
                lineToRelative(73.4f, -73.4f)
                curveToRelative(9.2f, -9.2f, 11.9f, -22.9f, 6.9f, -34.9f)
                reflectiveCurveTo(461f, 32f, 448f, 32f)
                lineTo(320f, 32f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                close()
                moveTo(412.6f, 273.7f)
                curveTo(407.2f, 262.8f, 396.1f, 256f, 384f, 256f)
                reflectiveCurveToRelative(-23.2f, 6.8f, -28.6f, 17.7f)
                lineToRelative(-80f, 160f)
                curveToRelative(-7.9f, 15.8f, -1.5f, 35f, 14.3f, 42.9f)
                reflectiveCurveToRelative(35f, 1.5f, 42.9f, -14.3f)
                lineToRelative(7.2f, -14.3f)
                lineToRelative(88.4f, 0f)
                lineToRelative(7.2f, 14.3f)
                curveToRelative(7.9f, 15.8f, 27.1f, 22.2f, 42.9f, 14.3f)
                reflectiveCurveToRelative(22.2f, -27.1f, 14.3f, -42.9f)
                lineToRelative(-80f, -160f)
                close()
                moveTo(384f, 359.6f)
                lineToRelative(20.2f, 40.4f)
                lineToRelative(-40.4f, 0f)
                lineToRelative(20.2f, -40.4f)
                close()
            }
        }.build()
        return _SortAlphaUpAlt!!
    }

@Suppress("ObjectPropertyName")
private var _SortAlphaUpAlt: ImageVector? = null
