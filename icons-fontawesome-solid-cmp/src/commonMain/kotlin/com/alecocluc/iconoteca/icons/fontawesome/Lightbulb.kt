package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Lightbulb: ImageVector
    get() {
        if (_Lightbulb != null) {
            return _Lightbulb!!
        }
        _Lightbulb = ImageVector.Builder(
            name = "Lightbulb",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(292.9f, 384f)
                curveToRelative(7.3f, -22.3f, 21.9f, -42.5f, 38.4f, -59.9f)
                curveToRelative(32.7f, -34.4f, 52.7f, -80.9f, 52.7f, -132.1f)
                curveToRelative(0f, -106f, -86f, -192f, -192f, -192f)
                reflectiveCurveTo(0f, 86f, 0f, 192f)
                curveToRelative(0f, 51.2f, 20f, 97.7f, 52.7f, 132.1f)
                curveToRelative(16.5f, 17.4f, 31.2f, 37.6f, 38.4f, 59.9f)
                lineToRelative(201.7f, 0f)
                close()
                moveTo(288f, 432f)
                lineToRelative(-192f, 0f)
                lineToRelative(0f, 16f)
                curveToRelative(0f, 44.2f, 35.8f, 80f, 80f, 80f)
                lineToRelative(32f, 0f)
                curveToRelative(44.2f, 0f, 80f, -35.8f, 80f, -80f)
                lineToRelative(0f, -16f)
                close()
                moveTo(184f, 112f)
                curveToRelative(-39.8f, 0f, -72f, 32.2f, -72f, 72f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                curveToRelative(0f, -66.3f, 53.7f, -120f, 120f, -120f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                close()
            }
        }.build()
        return _Lightbulb!!
    }

@Suppress("ObjectPropertyName")
private var _Lightbulb: ImageVector? = null
