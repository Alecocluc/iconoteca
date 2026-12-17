package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MapPin: ImageVector
    get() {
        if (_MapPin != null) {
            return _MapPin!!
        }
        _MapPin = ImageVector.Builder(
            name = "MapPin",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 284.4f)
                curveTo(256.1f, 269.9f, 304f, 212.5f, 304f, 144f)
                curveTo(304f, 64.5f, 239.5f, 0f, 160f, 0f)
                reflectiveCurveTo(16f, 64.5f, 16f, 144f)
                curveToRelative(0f, 68.5f, 47.9f, 125.9f, 112f, 140.4f)
                lineTo(128f, 480f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -195.6f)
                close()
                moveTo(168f, 96f)
                curveToRelative(-30.9f, 0f, -56f, 25.1f, -56f, 56f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                curveToRelative(0f, -57.4f, 46.6f, -104f, 104f, -104f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                close()
            }
        }.build()
        return _MapPin!!
    }

@Suppress("ObjectPropertyName")
private var _MapPin: ImageVector? = null
