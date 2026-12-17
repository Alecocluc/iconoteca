package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Egg: ImageVector
    get() {
        if (_Egg != null) {
            return _Egg!!
        }
        _Egg = ImageVector.Builder(
            name = "Egg",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 496f)
                curveTo(86f, 496f, 0f, 394f, 0f, 288f)
                curveTo(0f, 176f, 64f, 16f, 192f, 16f)
                reflectiveCurveTo(384f, 176f, 384f, 288f)
                curveToRelative(0f, 106f, -86f, 208f, -192f, 208f)
                close()
                moveTo(154.8f, 134f)
                curveToRelative(6.5f, -6f, 7f, -16.1f, 1f, -22.6f)
                reflectiveCurveToRelative(-16.1f, -7f, -22.6f, -1f)
                curveToRelative(-23.9f, 21.8f, -41.1f, 52.7f, -52.3f, 84.2f)
                curveToRelative(-11.2f, 31.6f, -16.9f, 65.1f, -16.9f, 93.5f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                reflectiveCurveToRelative(16f, -7.2f, 16f, -16f)
                curveToRelative(0f, -24.5f, 5f, -54.4f, 15.1f, -82.8f)
                curveToRelative(10.1f, -28.5f, 25f, -54.1f, 43.7f, -71.2f)
                close()
            }
        }.build()
        return _Egg!!
    }

@Suppress("ObjectPropertyName")
private var _Egg: ImageVector? = null
