package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.PiedPiper: ImageVector
    get() {
        if (_PiedPiper != null) {
            return _PiedPiper!!
        }
        _PiedPiper = ImageVector.Builder(
            name = "PiedPiper",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440.2f, 23.2f)
                curveToRelative(-26.7f, 6.8f, -68.1f, 28.5f, -114.6f, 67.5f)
                curveToRelative(-30.9f, -17.5f, -65.8f, -26.7f, -101.4f, -26.7f)
                curveToRelative(-114.9f, 0f, -208f, 93.1f, -208f, 208f)
                reflectiveCurveToRelative(93.1f, 208f, 208f, 208f)
                reflectiveCurveToRelative(208f, -93.1f, 208f, -208f)
                curveToRelative(0.1f, -54.1f, -21f, -106.1f, -58.7f, -144.8f)
                curveToRelative(-6.6f, 8.5f, -12.3f, 17.7f, -17f, 27.4f)
                curveToRelative(28.9f, 32.3f, 44.8f, 74.1f, 44.9f, 117.4f)
                curveToRelative(0f, 97.7f, -79.4f, 177.1f, -177.1f, 177.1f)
                curveToRelative(-30.8f, 0f, -61f, -8.1f, -87.6f, -23.4f)
                curveToRelative(82.9f, -107.3f, 150.8f, -37.8f, 184.3f, -226.6f)
                curveToRelative(5.8f, -32.6f, 28f, -94.3f, 126.2f, -160.2f)
                curveToRelative(8.1f, -5.4f, 2.4f, -18.1f, -7f, -15.7f)
                close()
                moveTo(109.3f, 406.4f)
                curveTo(89.8f, 389.8f, 74.2f, 369.2f, 63.5f, 346f)
                reflectiveCurveToRelative(-16.3f, -48.5f, -16.3f, -74f)
                curveToRelative(0f, -97.7f, 79.4f, -177.1f, 177.1f, -177.1f)
                curveToRelative(26.6f, 0f, 52.8f, 6.1f, 76.6f, 17.8f)
                curveToRelative(-66f, 62.1f, -126.9f, 152.9f, -191.6f, 293.8f)
                close()
            }
        }.build()
        return _PiedPiper!!
    }

@Suppress("ObjectPropertyName")
private var _PiedPiper: ImageVector? = null
