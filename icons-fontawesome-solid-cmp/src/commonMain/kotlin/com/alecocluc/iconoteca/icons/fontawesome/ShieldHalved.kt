package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ShieldHalved: ImageVector
    get() {
        if (_ShieldHalved != null) {
            return _ShieldHalved!!
        }
        _ShieldHalved = ImageVector.Builder(
            name = "ShieldHalved",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 0f)
                curveToRelative(4.6f, 0f, 9.2f, 1f, 13.4f, 2.9f)
                lineTo(457.8f, 82.8f)
                curveToRelative(22f, 9.3f, 38.4f, 31f, 38.3f, 57.2f)
                curveToRelative(-0.5f, 99.2f, -41.3f, 280.7f, -213.6f, 363.2f)
                curveToRelative(-16.7f, 8f, -36.1f, 8f, -52.8f, 0f)
                curveToRelative(-172.4f, -82.5f, -213.1f, -264f, -213.6f, -363.2f)
                curveToRelative(-0.1f, -26.2f, 16.3f, -47.9f, 38.3f, -57.2f)
                lineTo(242.7f, 2.9f)
                curveTo(246.9f, 1f, 251.4f, 0f, 256f, 0f)
                close()
                moveToRelative(0f, 66.8f)
                lineToRelative(0f, 378.1f)
                curveToRelative(138f, -66.8f, 175.1f, -214.8f, 176f, -303.4f)
                lineToRelative(-176f, -74.6f)
                lineToRelative(0f, 0f)
                close()
            }
        }.build()
        return _ShieldHalved!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldHalved: ImageVector? = null
