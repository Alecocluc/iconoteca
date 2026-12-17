package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.ArchLinux: ImageVector
    get() {
        if (_ArchLinux != null) {
            return _ArchLinux!!
        }
        _ArchLinux = ImageVector.Builder(
            name = "ArchLinux",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288.7f, -7.8f)
                curveToRelative(-24.1f, 59f, -38.6f, 97.7f, -65.4f, 155f)
                curveToRelative(16.4f, 17.4f, 36.6f, 37.6f, 69.4f, 60.5f)
                curveToRelative(-35.2f, -14.5f, -59.2f, -28.9f, -77.2f, -44f)
                curveToRelative(-34.3f, 71.6f, -88.1f, 173.5f, -197.2f, 369.4f)
                curveToRelative(85.7f, -49.5f, 152.2f, -80f, 214.1f, -91.6f)
                curveToRelative(-2.7f, -11.4f, -4.1f, -23.8f, -4f, -36.7f)
                lineToRelative(0.1f, -2.7f)
                curveToRelative(1.4f, -54.9f, 29.9f, -97.2f, 63.8f, -94.4f)
                reflectiveCurveToRelative(60.2f, 49.8f, 58.8f, 104.7f)
                curveToRelative(-0.3f, 10.3f, -1.4f, 20.2f, -3.4f, 29.4f)
                curveToRelative(61.2f, 12f, 127f, 42.4f, 211.6f, 91.2f)
                curveToRelative(-16.7f, -30.7f, -31.6f, -58.3f, -45.8f, -84.7f)
                curveToRelative(-22.4f, -17.4f, -45.7f, -39.9f, -93.3f, -64.4f)
                curveToRelative(32.7f, 8.5f, 56.3f, 18.3f, 74.5f, 29.3f)
                curveToRelative(-144.5f, -269.1f, -156.2f, -304.8f, -205.8f, -421.1f)
                close()
            }
        }.build()
        return _ArchLinux!!
    }

@Suppress("ObjectPropertyName")
private var _ArchLinux: ImageVector? = null
