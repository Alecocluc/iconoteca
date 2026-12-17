package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PlaneSlash: ImageVector
    get() {
        if (_PlaneSlash != null) {
            return _PlaneSlash!!
        }
        _PlaneSlash = ImageVector.Builder(
            name = "PlaneSlash",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(41f, -24.9f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                reflectiveCurveTo(-2.3f, -0.3f, 7f, 9.1f)
                lineToRelative(528f, 528f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(-183.4f, -183.4f)
                lineToRelative(7.1f, -7.7f)
                lineToRelative(127.3f, 0f)
                curveToRelative(30.9f, 0f, 56f, -25.1f, 56f, -56f)
                reflectiveCurveToRelative(-25.1f, -56f, -56f, -56f)
                lineTo(392.7f, 200f)
                lineTo(233.5f, 26.4f)
                curveTo(227.5f, 19.8f, 218.9f, 16f, 209.9f, 16f)
                lineToRelative(-43.7f, 0f)
                curveToRelative(-10.9f, 0f, -18.6f, 10.7f, -15.2f, 21.1f)
                lineTo(175.1f, 109.2f)
                lineTo(41f, -24.9f)
                close()
                moveTo(130.2f, 200f)
                lineToRelative(-24.6f, 0f)
                lineToRelative(-52.8f, -66f)
                curveToRelative(-3f, -3.8f, -7.6f, -6f, -12.5f, -6f)
                lineToRelative(-19.8f, 0f)
                curveToRelative(-10.4f, 0f, -18f, 9.8f, -15.5f, 19.9f)
                lineTo(32f, 256f)
                lineTo(5f, 364.1f)
                curveTo(2.4f, 374.2f, 10.1f, 384f, 20.5f, 384f)
                lineToRelative(19.8f, 0f)
                curveToRelative(4.9f, 0f, 9.5f, -2.2f, 12.5f, -6f)
                lineToRelative(52.8f, -66f)
                lineToRelative(99.7f, 0f)
                lineToRelative(-54.3f, 162.9f)
                curveToRelative(-3.5f, 10.4f, 4.3f, 21.1f, 15.2f, 21.1f)
                lineToRelative(43.7f, 0f)
                curveToRelative(9f, 0f, 17.5f, -3.8f, 23.6f, -10.4f)
                lineTo(320.7f, 390.5f)
                lineTo(130.2f, 200f)
                close()
            }
        }.build()
        return _PlaneSlash!!
    }

@Suppress("ObjectPropertyName")
private var _PlaneSlash: ImageVector? = null
