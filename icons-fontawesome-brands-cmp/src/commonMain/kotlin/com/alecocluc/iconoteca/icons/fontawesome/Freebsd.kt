package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Freebsd: ImageVector
    get() {
        if (_Freebsd != null) {
            return _Freebsd!!
        }
        _Freebsd = ImageVector.Builder(
            name = "Freebsd",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(303.7f, 96.2f)
                curveToRelative(11.1f, -11.1f, 115.5f, -77f, 139.2f, -53.2f)
                curveToRelative(23.7f, 23.7f, -42.1f, 128.1f, -53.2f, 139.2f)
                reflectiveCurveToRelative(-39.4f, 0.9f, -63.1f, -22.9f)
                curveToRelative(-23.8f, -23.7f, -34.1f, -52f, -22.9f, -63.1f)
                close()
                moveTo(109.9f, 68.1f)
                curveTo(73.6f, 47.5f, 22f, 24.6f, 5.6f, 41.1f)
                curveTo(-11f, 57.7f, 12.7f, 110.5f, 33.5f, 146.8f)
                curveTo(52f, 114.6f, 78.3f, 87.5f, 109.9f, 68.1f)
                close()
                moveTo(406.7f, 174f)
                curveToRelative(3.3f, 11.3f, 2.7f, 20.7f, -2.7f, 26.1f)
                curveToRelative(-20.3f, 20.3f, -87.5f, -27f, -109.3f, -70.1f)
                curveToRelative(-18f, -32.3f, -11.1f, -53.4f, 14.9f, -48.7f)
                curveToRelative(5.7f, -3.6f, 12.3f, -7.6f, 19.6f, -11.6f)
                curveToRelative(-29.8f, -15.5f, -63.6f, -24.3f, -99.5f, -24.3f)
                curveToRelative(-119.1f, 0f, -215.6f, 96.5f, -215.6f, 215.6f)
                curveToRelative(0f, 119f, 96.5f, 215.6f, 215.6f, 215.6f)
                reflectiveCurveTo(445.3f, 380.1f, 445.3f, 261f)
                curveToRelative(0f, -38.4f, -10.1f, -74.5f, -27.7f, -105.8f)
                curveToRelative(-3.9f, 7f, -7.6f, 13.3f, -10.9f, 18.8f)
                close()
            }
        }.build()
        return _Freebsd!!
    }

@Suppress("ObjectPropertyName")
private var _Freebsd: ImageVector? = null
