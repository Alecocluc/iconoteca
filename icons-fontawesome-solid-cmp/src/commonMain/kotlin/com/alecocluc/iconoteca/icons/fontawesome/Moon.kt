package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Moon: ImageVector
    get() {
        if (_Moon != null) {
            return _Moon!!
        }
        _Moon = ImageVector.Builder(
            name = "Moon",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 0f)
                curveTo(114.6f, 0f, 0f, 114.6f, 0f, 256f)
                reflectiveCurveTo(114.6f, 512f, 256f, 512f)
                curveToRelative(68.8f, 0f, 131.3f, -27.2f, 177.3f, -71.4f)
                curveToRelative(7.3f, -7f, 9.4f, -17.9f, 5.3f, -27.1f)
                reflectiveCurveToRelative(-13.7f, -14.9f, -23.8f, -14.1f)
                curveToRelative(-4.9f, 0.4f, -9.8f, 0.6f, -14.8f, 0.6f)
                curveToRelative(-101.6f, 0f, -184f, -82.4f, -184f, -184f)
                curveToRelative(0f, -72.1f, 41.5f, -134.6f, 102.1f, -164.8f)
                curveToRelative(9.1f, -4.5f, 14.3f, -14.3f, 13.1f, -24.4f)
                reflectiveCurveTo(322.6f, 8.5f, 312.7f, 6.3f)
                curveTo(294.4f, 2.2f, 275.4f, 0f, 256f, 0f)
                close()
            }
        }.build()
        return _Moon!!
    }

@Suppress("ObjectPropertyName")
private var _Moon: ImageVector? = null
