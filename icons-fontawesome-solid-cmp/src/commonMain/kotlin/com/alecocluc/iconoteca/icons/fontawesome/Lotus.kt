package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Lotus: ImageVector
    get() {
        if (_Lotus != null) {
            return _Lotus!!
        }
        _Lotus = ImageVector.Builder(
            name = "Lotus",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(169.7f, 227.5f)
                curveToRelative(34.3f, 18.7f, 64.5f, 44.1f, 88.8f, 74.5f)
                curveToRelative(11.1f, 13.9f, 21f, 28.9f, 29.4f, 44.8f)
                curveToRelative(8.5f, -15.9f, 18.3f, -30.8f, 29.4f, -44.8f)
                curveToRelative(24.3f, -30.5f, 54.5f, -55.9f, 88.8f, -74.5f)
                curveToRelative(41.7f, -22.7f, 89.4f, -35.5f, 139.7f, -35.5f)
                lineToRelative(9.9f, 0f)
                curveToRelative(11.1f, 0f, 20.1f, 9f, 20.1f, 20.1f)
                curveToRelative(0f, 148f, -119.9f, 267.9f, -267.9f, 267.9f)
                lineToRelative(-40.2f, 0f)
                curveTo(119.9f, 480f, 0f, 360.1f, 0f, 212.1f)
                curveTo(0f, 201f, 9f, 192f, 20.1f, 192f)
                lineToRelative(9.9f, 0f)
                curveToRelative(50.4f, 0f, 98.1f, 12.8f, 139.7f, 35.5f)
                close()
                moveTo(303.9f, 38f)
                curveToRelative(16.9f, 15.9f, 61.4f, 63.4f, 89f, 142.3f)
                curveToRelative(-40.1f, 20.2f, -75.8f, 48.2f, -104.9f, 82.1f)
                curveToRelative(-29.2f, -33.9f, -64.8f, -61.8f, -104.9f, -82.1f)
                curveToRelative(27.6f, -78.9f, 72.2f, -126.4f, 89f, -142.3f)
                curveToRelative(4.3f, -4.1f, 10f, -6f, 15.9f, -6f)
                reflectiveCurveToRelative(11.6f, 2f, 15.9f, 6f)
                close()
            }
        }.build()
        return _Lotus!!
    }

@Suppress("ObjectPropertyName")
private var _Lotus: ImageVector? = null
