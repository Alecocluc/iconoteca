package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Droplet: ImageVector
    get() {
        if (_Droplet != null) {
            return _Droplet!!
        }
        _Droplet = ImageVector.Builder(
            name = "Droplet",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 512f)
                curveTo(86f, 512f, 0f, 426f, 0f, 320f)
                curveTo(0f, 228.8f, 130.2f, 45.9f, 166.6f, -3.5f)
                curveTo(172.5f, -11.5f, 181.8f, -16f, 191.8f, -16f)
                lineToRelative(0.4f, 0f)
                curveToRelative(10f, 0f, 19.3f, 4.5f, 25.2f, 12.5f)
                curveToRelative(36.4f, 49.4f, 166.6f, 232.3f, 166.6f, 323.5f)
                curveToRelative(0f, 106f, -86f, 192f, -192f, 192f)
                close()
                moveTo(112f, 312f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                curveToRelative(0f, 75.1f, 60.9f, 136f, 136f, 136f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                curveToRelative(-48.6f, 0f, -88f, -39.4f, -88f, -88f)
                close()
            }
        }.build()
        return _Droplet!!
    }

@Suppress("ObjectPropertyName")
private var _Droplet: ImageVector? = null
