package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.DrumstickBite: ImageVector
    get() {
        if (_DrumstickBite != null) {
            return _DrumstickBite!!
        }
        _DrumstickBite = ImageVector.Builder(
            name = "DrumstickBite",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 265.2f)
                curveToRelative(0f, 8.5f, -3.4f, 16.6f, -9.4f, 22.6f)
                lineToRelative(-26.8f, 26.8f)
                curveToRelative(-12.3f, 12.3f, -32.5f, 11.4f, -49.4f, 7.2f)
                curveToRelative(-4.6f, -1.1f, -9.5f, -1.8f, -14.5f, -1.8f)
                curveToRelative(-33.1f, 0f, -60f, 26.9f, -60f, 60f)
                reflectiveCurveToRelative(26.9f, 60f, 60f, 60f)
                curveToRelative(6.3f, 0f, 12f, 5.7f, 12f, 12f)
                curveToRelative(0f, 33.1f, 26.9f, 60f, 60f, 60f)
                reflectiveCurveToRelative(60f, -26.9f, 60f, -60f)
                curveToRelative(0f, -5f, -0.6f, -9.8f, -1.8f, -14.5f)
                curveToRelative(-4.2f, -16.9f, -5.2f, -37.1f, 7.2f, -49.4f)
                lineToRelative(26.8f, -26.8f)
                curveToRelative(6f, -6f, 14.1f, -9.4f, 22.6f, -9.4f)
                lineToRelative(89.2f, 0f)
                curveToRelative(6.3f, 0f, 12.4f, -0.3f, 18.5f, -1f)
                curveToRelative(11.9f, -1.2f, 16.4f, -15.5f, 10.8f, -26f)
                curveToRelative(-8.5f, -15.8f, -13.3f, -33.8f, -13.3f, -53f)
                curveToRelative(0f, -61.9f, 50.1f, -112f, 112f, -112f)
                curveToRelative(8f, 0f, 15.7f, 0.8f, 23.2f, 2.4f)
                curveToRelative(11.7f, 2.5f, 24.1f, -5.9f, 22f, -17.6f)
                curveToRelative(-14.7f, -82.3f, -86.7f, -144.8f, -173.2f, -144.8f)
                curveToRelative(-97.2f, 0f, -176f, 78.8f, -176f, 176f)
                lineToRelative(0f, 89.2f)
                close()
            }
        }.build()
        return _DrumstickBite!!
    }

@Suppress("ObjectPropertyName")
private var _DrumstickBite: ImageVector? = null
