package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.A: ImageVector
    get() {
        if (_A != null) {
            return _A!!
        }
        _A = ImageVector.Builder(
            name = "A",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(221.5f, 51.7f)
                curveTo(216.6f, 39.8f, 204.9f, 32f, 192f, 32f)
                reflectiveCurveToRelative(-24.6f, 7.8f, -29.5f, 19.7f)
                curveToRelative(-93.3f, 224f, -146.7f, 352f, -160f, 384f)
                curveToRelative(-6.8f, 16.3f, 0.9f, 35f, 17.2f, 41.8f)
                reflectiveCurveToRelative(35f, -0.9f, 41.8f, -17.2f)
                lineToRelative(31.8f, -76.3f)
                lineToRelative(197.3f, 0f)
                lineToRelative(31.8f, 76.3f)
                curveToRelative(6.8f, 16.3f, 25.5f, 24f, 41.8f, 17.2f)
                reflectiveCurveToRelative(24f, -25.5f, 17.2f, -41.8f)
                curveToRelative(-13.3f, -32f, -66.7f, -160f, -160f, -384f)
                close()
                moveTo(264f, 320f)
                lineToRelative(-144f, 0f)
                lineToRelative(72f, -172.8f)
                lineToRelative(72f, 172.8f)
                close()
            }
        }.build()
        return _A!!
    }

@Suppress("ObjectPropertyName")
private var _A: ImageVector? = null
