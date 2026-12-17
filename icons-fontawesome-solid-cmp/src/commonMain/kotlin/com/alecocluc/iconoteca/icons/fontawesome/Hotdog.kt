package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Hotdog: ImageVector
    get() {
        if (_Hotdog != null) {
            return _Hotdog!!
        }
        _Hotdog = ImageVector.Builder(
            name = "Hotdog",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288f, 0f)
                curveToRelative(-20.5f, 0f, -40.1f, 8.1f, -54.6f, 22.6f)
                lineTo(22.6f, 233.4f)
                curveTo(8.1f, 247.9f, 0f, 267.5f, 0f, 288f)
                curveTo(0f, 300.2f, 2.9f, 312.1f, 8.2f, 322.7f)
                lineTo(322.7f, 8.2f)
                curveTo(312.1f, 2.9f, 300.2f, 0f, 288f, 0f)
                close()
                moveTo(224f, 512f)
                curveToRelative(20.5f, 0f, 40.1f, -8.1f, 54.6f, -22.6f)
                lineTo(489.4f, 278.6f)
                curveToRelative(14.5f, -14.5f, 22.6f, -34.1f, 22.6f, -54.6f)
                curveToRelative(0f, -12.2f, -2.9f, -24.1f, -8.2f, -34.7f)
                lineTo(189.3f, 503.8f)
                curveToRelative(10.7f, 5.4f, 22.6f, 8.2f, 34.7f, 8.2f)
                close()
                moveTo(456.6f, 168.6f)
                curveToRelative(31.2f, -31.2f, 31.2f, -81.9f, 0f, -113.1f)
                reflectiveCurveToRelative(-81.9f, -31.2f, -113.1f, 0f)
                lineToRelative(-288f, 288f)
                curveToRelative(-31.2f, 31.2f, -31.2f, 81.9f, 0f, 113.1f)
                reflectiveCurveToRelative(81.9f, 31.2f, 113.1f, 0f)
                lineToRelative(288f, -288f)
                close()
            }
        }.build()
        return _Hotdog!!
    }

@Suppress("ObjectPropertyName")
private var _Hotdog: ImageVector? = null
