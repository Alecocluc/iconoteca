package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SackXmark: ImageVector
    get() {
        if (_SackXmark != null) {
            return _SackXmark!!
        }
        _SackXmark = ImageVector.Builder(
            name = "SackXmark",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(328f, 112f)
                lineToRelative(-144f, 0f)
                lineToRelative(-37.3f, -74.5f)
                curveToRelative(-1.8f, -3.6f, -2.7f, -7.6f, -2.7f, -11.6f)
                curveToRelative(0f, -14.3f, 11.6f, -25.9f, 25.9f, -25.9f)
                lineTo(342.1f, 0f)
                curveToRelative(14.3f, 0f, 25.9f, 11.6f, 25.9f, 25.9f)
                curveToRelative(0f, 4f, -0.9f, 8f, -2.7f, 11.6f)
                lineTo(328f, 112f)
                close()
                moveTo(169.6f, 160f)
                lineToRelative(172.8f, 0f)
                lineToRelative(48.7f, 40.6f)
                curveTo(457.6f, 256f, 496f, 338f, 496f, 424.5f)
                curveTo(496f, 472.8f, 456.8f, 512f, 408.5f, 512f)
                lineToRelative(-305.1f, 0f)
                curveTo(55.2f, 512f, 16f, 472.8f, 16f, 424.5f)
                curveTo(16f, 338f, 54.4f, 256f, 120.9f, 200.6f)
                lineTo(169.6f, 160f)
                close()
                moveTo(323.9f, 284.1f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                lineToRelative(-33.9f, 33.9f)
                lineToRelative(-33.9f, -33.9f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                reflectiveCurveToRelative(-9.4f, 24.6f, 0f, 33.9f)
                lineToRelative(33.9f, 33.9f)
                lineToRelative(-33.9f, 33.9f)
                curveToRelative(-9.4f, 9.4f, -9.4f, 24.6f, 0f, 33.9f)
                reflectiveCurveToRelative(24.6f, 9.4f, 33.9f, 0f)
                lineToRelative(33.9f, -33.9f)
                lineToRelative(33.9f, 33.9f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(-33.9f, -33.9f)
                lineToRelative(33.9f, -33.9f)
                curveToRelative(9.4f, -9.4f, 9.4f, -24.6f, 0f, -33.9f)
                close()
            }
        }.build()
        return _SackXmark!!
    }

@Suppress("ObjectPropertyName")
private var _SackXmark: ImageVector? = null
