package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Icicles: ImageVector
    get() {
        if (_Icicles != null) {
            return _Icicles!!
        }
        _Icicles = ImageVector.Builder(
            name = "Icicles",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(75.8f, 304.8f)
                lineTo(1f, 35.7f)
                curveTo(0.3f, 33.2f, 0f, 30.7f, 0f, 28.2f)
                curveTo(0f, 12.6f, 12.6f, 0f, 28.2f, 0f)
                lineTo(482.4f, 0f)
                curveToRelative(16.3f, 0f, 29.6f, 13.2f, 29.6f, 29.6f)
                curveToRelative(0f, 1.6f, -0.1f, 3.3f, -0.4f, 4.9f)
                lineTo(434.6f, 496.1f)
                curveToRelative(-1.5f, 9.2f, -9.5f, 15.9f, -18.8f, 15.9f)
                curveToRelative(-9.2f, 0f, -17.1f, -6.6f, -18.7f, -15.6f)
                lineTo(336f, 160f)
                lineTo(307.2f, 303.9f)
                curveToRelative(-1.9f, 9.3f, -10.1f, 16.1f, -19.6f, 16.1f)
                curveToRelative(-9.2f, 0f, -17.2f, -6.2f, -19.4f, -15.1f)
                lineTo(240f, 192f)
                lineTo(210.6f, 368.2f)
                curveToRelative(-1.5f, 9.1f, -9.4f, 15.8f, -18.6f, 15.8f)
                reflectiveCurveToRelative(-17.1f, -6.7f, -18.6f, -15.8f)
                lineTo(144f, 192f)
                lineTo(115.9f, 304.3f)
                curveToRelative(-2.3f, 9.2f, -10.6f, 15.7f, -20.1f, 15.7f)
                curveToRelative(-9.3f, 0f, -17.5f, -6.2f, -20f, -15.2f)
                close()
            }
        }.build()
        return _Icicles!!
    }

@Suppress("ObjectPropertyName")
private var _Icicles: ImageVector? = null
