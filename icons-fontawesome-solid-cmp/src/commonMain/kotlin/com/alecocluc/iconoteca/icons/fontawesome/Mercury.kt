package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Mercury: ImageVector
    get() {
        if (_Mercury != null) {
            return _Mercury!!
        }
        _Mercury = ImageVector.Builder(
            name = "Mercury",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(117f, -4f)
                curveTo(106f, -17.8f, 85.8f, -20f, 72.1f, -9f)
                reflectiveCurveToRelative(-16f, 31.2f, -5f, 45f)
                curveTo(74.9f, 45.7f, 83.7f, 54.5f, 93.5f, 62.1f)
                curveTo(46.7f, 93.7f, 16f, 147.3f, 16f, 208f)
                curveTo(16f, 294.3f, 78.1f, 366.1f, 160f, 381.1f)
                lineToRelative(0f, 34.9f)
                lineToRelative(-32f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -32f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, -34.9f)
                curveToRelative(81.9f, -15f, 144f, -86.8f, 144f, -173.1f)
                curveToRelative(0f, -60.7f, -30.7f, -114.3f, -77.5f, -145.9f)
                curveToRelative(9.8f, -7.7f, 18.7f, -16.4f, 26.4f, -26.1f)
                curveToRelative(11.1f, -13.8f, 8.8f, -33.9f, -5f, -45f)
                reflectiveCurveTo(278f, -17.8f, 267f, -4f)
                curveToRelative(-17.6f, 22f, -44.7f, 36f, -75f, 36f)
                reflectiveCurveTo(134.7f, 18f, 117f, -4f)
                close()
                moveToRelative(75f, 324f)
                curveToRelative(-61.9f, 0f, -112f, -50.1f, -112f, -112f)
                reflectiveCurveTo(130.1f, 96f, 192f, 96f)
                reflectiveCurveTo(304f, 146.1f, 304f, 208f)
                curveToRelative(0f, 61.8f, -50.1f, 112f, -111.9f, 112f)
                lineToRelative(-0.1f, 0f)
                close()
            }
        }.build()
        return _Mercury!!
    }

@Suppress("ObjectPropertyName")
private var _Mercury: ImageVector? = null
