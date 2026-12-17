package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Bullhorn: ImageVector
    get() {
        if (_Bullhorn != null) {
            return _Bullhorn!!
        }
        _Bullhorn = ImageVector.Builder(
            name = "Bullhorn",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(461.2f, 18.9f)
                curveTo(472.7f, 24f, 480f, 35.4f, 480f, 48f)
                lineToRelative(0f, 416f)
                curveToRelative(0f, 12.6f, -7.3f, 24f, -18.8f, 29.1f)
                reflectiveCurveToRelative(-24.8f, 3.2f, -34.3f, -5.1f)
                lineToRelative(-46.6f, -40.7f)
                curveToRelative(-43.6f, -38.1f, -98.7f, -60.3f, -156.4f, -63f)
                lineToRelative(0f, 95.7f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-32f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -96f)
                curveTo(57.3f, 384f, 0f, 326.7f, 0f, 256f)
                reflectiveCurveTo(57.3f, 128f, 128f, 128f)
                lineToRelative(84.5f, 0f)
                curveToRelative(61.8f, -0.2f, 121.4f, -22.7f, 167.9f, -63.3f)
                lineToRelative(46.6f, -40.7f)
                curveToRelative(9.4f, -8.3f, 22.9f, -10.2f, 34.3f, -5.1f)
                close()
                moveTo(224f, 320f)
                lineToRelative(0f, 0.2f)
                curveToRelative(70.3f, 2.7f, 137.8f, 28.5f, 192f, 73.4f)
                lineToRelative(0f, -275.3f)
                curveToRelative(-54.2f, 44.9f, -121.7f, 70.7f, -192f, 73.4f)
                lineTo(224f, 320f)
                close()
            }
        }.build()
        return _Bullhorn!!
    }

@Suppress("ObjectPropertyName")
private var _Bullhorn: ImageVector? = null
