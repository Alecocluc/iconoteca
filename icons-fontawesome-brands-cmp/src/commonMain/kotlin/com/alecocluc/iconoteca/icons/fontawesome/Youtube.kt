package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Youtube: ImageVector
    get() {
        if (_Youtube != null) {
            return _Youtube!!
        }
        _Youtube = ImageVector.Builder(
            name = "Youtube",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(549.7f, 124.1f)
                curveTo(543.5f, 100.4f, 524.9f, 81.8f, 501.4f, 75.5f)
                curveTo(458.9f, 64f, 288.1f, 64f, 288.1f, 64f)
                reflectiveCurveTo(117.3f, 64f, 74.7f, 75.5f)
                curveTo(51.2f, 81.8f, 32.7f, 100.4f, 26.4f, 124.1f)
                curveTo(15f, 167f, 15f, 256.4f, 15f, 256.4f)
                reflectiveCurveToRelative(0f, 89.4f, 11.4f, 132.3f)
                curveToRelative(6.3f, 23.6f, 24.8f, 41.5f, 48.3f, 47.8f)
                curveToRelative(42.6f, 11.5f, 213.4f, 11.5f, 213.4f, 11.5f)
                reflectiveCurveToRelative(170.8f, 0f, 213.4f, -11.5f)
                curveToRelative(23.5f, -6.3f, 42f, -24.2f, 48.3f, -47.8f)
                curveToRelative(11.4f, -42.9f, 11.4f, -132.3f, 11.4f, -132.3f)
                reflectiveCurveToRelative(0f, -89.4f, -11.4f, -132.3f)
                close()
                moveTo(232.2f, 337.6f)
                lineToRelative(0f, -162.4f)
                lineToRelative(142.7f, 81.2f)
                lineToRelative(-142.7f, 81.2f)
                close()
            }
        }.build()
        return _Youtube!!
    }

@Suppress("ObjectPropertyName")
private var _Youtube: ImageVector? = null
