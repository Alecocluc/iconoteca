package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.GlassWater: ImageVector
    get() {
        if (_GlassWater != null) {
            return _GlassWater!!
        }
        _GlassWater = ImageVector.Builder(
            name = "GlassWater",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 0f)
                curveTo(23.1f, 0f, 14.6f, 3.7f, 8.6f, 10.2f)
                reflectiveCurveTo(-0.6f, 25.4f, 0.1f, 34.3f)
                lineTo(28.9f, 437.7f)
                curveToRelative(3f, 41.9f, 37.8f, 74.3f, 79.8f, 74.3f)
                lineToRelative(166.6f, 0f)
                curveToRelative(42f, 0f, 76.8f, -32.4f, 79.8f, -74.3f)
                lineTo(383.9f, 34.3f)
                curveToRelative(0.6f, -8.9f, -2.4f, -17.6f, -8.5f, -24.1f)
                reflectiveCurveTo(360.9f, 0f, 352f, 0f)
                lineTo(32f, 0f)
                close()
                moveTo(73f, 156.5f)
                lineToRelative(-6.6f, -92.5f)
                lineToRelative(251.3f, 0f)
                lineToRelative(-6.6f, 92.5f)
                lineToRelative(-24.2f, 12.1f)
                curveToRelative(-19.4f, 9.7f, -42.2f, 9.7f, -61.6f, 0f)
                curveToRelative(-20.9f, -10.4f, -45.5f, -10.4f, -66.4f, 0f)
                curveToRelative(-19.4f, 9.7f, -42.2f, 9.7f, -61.6f, 0f)
                lineTo(73f, 156.5f)
                close()
            }
        }.build()
        return _GlassWater!!
    }

@Suppress("ObjectPropertyName")
private var _GlassWater: ImageVector? = null
