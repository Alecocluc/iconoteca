package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ArrowsSpin: ImageVector
    get() {
        if (_ArrowsSpin != null) {
            return _ArrowsSpin!!
        }
        _ArrowsSpin = ImageVector.Builder(
            name = "ArrowsSpin",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(481.7f, 240.1f)
                curveToRelative(-17.6f, -1.2f, -32.9f, 12f, -34.2f, 29.7f)
                curveToRelative(-3.3f, 47f, -23.6f, 89.4f, -54.8f, 121f)
                lineTo(361f, 359f)
                curveToRelative(-6.9f, -6.9f, -17.2f, -8.9f, -26.2f, -5.2f)
                reflectiveCurveTo(320f, 366.3f, 320f, 376f)
                lineToRelative(0f, 112f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineToRelative(112f, 0f)
                curveToRelative(9.7f, 0f, 18.5f, -5.8f, 22.2f, -14.8f)
                reflectiveCurveToRelative(1.7f, -19.3f, -5.2f, -26.2f)
                lineToRelative(-35f, -35f)
                curveToRelative(41.7f, -42.2f, 68.9f, -98.8f, 73.4f, -161.8f)
                curveToRelative(1.2f, -17.6f, -12f, -32.9f, -29.7f, -34.2f)
                close()
                moveTo(39f, 41f)
                lineTo(74f, 76f)
                curveToRelative(-41.7f, 42.2f, -68.9f, 98.8f, -73.4f, 161.8f)
                curveToRelative(-1.2f, 17.6f, 12f, 32.9f, 29.7f, 34.2f)
                reflectiveCurveToRelative(32.9f, -12f, 34.2f, -29.7f)
                curveToRelative(3.3f, -47f, 23.6f, -89.4f, 54.8f, -121f)
                lineTo(151f, 153f)
                curveToRelative(6.9f, 6.9f, 17.2f, 8.9f, 26.2f, 5.2f)
                reflectiveCurveTo(192f, 145.7f, 192f, 136f)
                lineToRelative(0f, -112f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                lineTo(56f, 0f)
                curveTo(46.3f, 0f, 37.5f, 5.8f, 33.8f, 14.8f)
                reflectiveCurveTo(32.2f, 34.1f, 39f, 41f)
                close()
                moveToRelative(201f, -10.7f)
                curveToRelative(-1.2f, 17.6f, 12f, 32.9f, 29.7f, 34.2f)
                curveToRelative(47f, 3.3f, 89.4f, 23.6f, 121f, 54.8f)
                lineTo(359f, 151f)
                curveToRelative(-6.9f, 6.9f, -8.9f, 17.2f, -5.2f, 26.2f)
                reflectiveCurveTo(366.3f, 192f, 376f, 192f)
                lineToRelative(112f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -112f)
                curveToRelative(0f, -9.7f, -5.8f, -18.5f, -14.8f, -22.2f)
                reflectiveCurveTo(477.9f, 32.2f, 471f, 39f)
                lineTo(436f, 74f)
                curveToRelative(-42.2f, -41.7f, -98.8f, -68.9f, -161.8f, -73.4f)
                curveToRelative(-17.6f, -1.2f, -32.9f, 12f, -34.2f, 29.7f)
                close()
                moveTo(41f, 473f)
                lineToRelative(35f, -35f)
                curveToRelative(42.2f, 41.7f, 98.8f, 68.9f, 161.8f, 73.4f)
                curveToRelative(17.6f, 1.2f, 32.9f, -12f, 34.2f, -29.7f)
                reflectiveCurveToRelative(-12f, -32.9f, -29.7f, -34.2f)
                curveToRelative(-47f, -3.3f, -89.4f, -23.6f, -121f, -54.8f)
                lineTo(153f, 361f)
                curveToRelative(6.9f, -6.9f, 8.9f, -17.2f, 5.2f, -26.2f)
                reflectiveCurveTo(145.7f, 320f, 136f, 320f)
                lineTo(24f, 320f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                lineTo(0f, 456f)
                curveToRelative(0f, 9.7f, 5.8f, 18.5f, 14.8f, 22.2f)
                reflectiveCurveTo(34.1f, 479.8f, 41f, 473f)
                close()
            }
        }.build()
        return _ArrowsSpin!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsSpin: ImageVector? = null
