package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ArrowsRotate: ImageVector
    get() {
        if (_ArrowsRotate != null) {
            return _ArrowsRotate!!
        }
        _ArrowsRotate = ImageVector.Builder(
            name = "ArrowsRotate",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(65.9f, 228.5f)
                curveToRelative(13.3f, -93f, 93.4f, -164.5f, 190.1f, -164.5f)
                curveToRelative(53f, 0f, 101f, 21.5f, 135.8f, 56.2f)
                curveToRelative(0.2f, 0.2f, 0.4f, 0.4f, 0.6f, 0.6f)
                lineToRelative(7.6f, 7.2f)
                lineToRelative(-47.9f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(128f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -128f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 53.4f)
                lineToRelative(-11.3f, -10.7f)
                curveTo(390.5f, 28.6f, 326.5f, 0f, 256f, 0f)
                curveTo(127f, 0f, 20.3f, 95.4f, 2.6f, 219.5f)
                curveTo(0.1f, 237f, 12.2f, 253.2f, 29.7f, 255.7f)
                reflectiveCurveToRelative(33.7f, -9.7f, 36.2f, -27.1f)
                close()
                moveToRelative(443.5f, 64f)
                curveToRelative(2.5f, -17.5f, -9.7f, -33.7f, -27.1f, -36.2f)
                reflectiveCurveToRelative(-33.7f, 9.7f, -36.2f, 27.1f)
                curveToRelative(-13.3f, 93f, -93.4f, 164.5f, -190.1f, 164.5f)
                curveToRelative(-53f, 0f, -101f, -21.5f, -135.8f, -56.2f)
                curveToRelative(-0.2f, -0.2f, -0.4f, -0.4f, -0.6f, -0.6f)
                lineToRelative(-7.6f, -7.2f)
                lineToRelative(47.9f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineTo(32f, 320f)
                curveToRelative(-8.5f, 0f, -16.7f, 3.4f, -22.7f, 9.5f)
                reflectiveCurveTo(-0.1f, 343.7f, 0f, 352.3f)
                lineToRelative(1f, 127f)
                curveToRelative(0.1f, 17.7f, 14.6f, 31.9f, 32.3f, 31.7f)
                reflectiveCurveTo(65.2f, 496.4f, 65f, 478.7f)
                lineToRelative(-0.4f, -51.5f)
                lineToRelative(10.7f, 10.1f)
                curveToRelative(46.3f, 46.1f, 110.2f, 74.7f, 180.7f, 74.7f)
                curveToRelative(129f, 0f, 235.7f, -95.4f, 253.4f, -219.5f)
                close()
            }
        }.build()
        return _ArrowsRotate!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsRotate: ImageVector? = null
