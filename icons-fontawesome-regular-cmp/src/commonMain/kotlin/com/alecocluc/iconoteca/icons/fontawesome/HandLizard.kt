package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.HandLizard: ImageVector
    get() {
        if (_HandLizard != null) {
            return _HandLizard!!
        }
        _HandLizard = ImageVector.Builder(
            name = "HandLizard",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(72f, 112f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(168f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                reflectiveCurveToRelative(-28.7f, 64f, -64f, 64f)
                lineToRelative(-104f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(152f, 0f)
                curveToRelative(4.5f, 0f, 8.9f, 1.3f, 12.7f, 3.6f)
                lineToRelative(64f, 40f)
                curveToRelative(7f, 4.4f, 11.3f, 12.1f, 11.3f, 20.4f)
                lineToRelative(0f, 24f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -10.7f)
                lineToRelative(-46.9f, -29.3f)
                lineToRelative(-145.1f, 0f)
                curveToRelative(-39.8f, 0f, -72f, -32.2f, -72f, -72f)
                reflectiveCurveToRelative(32.2f, -72f, 72f, -72f)
                lineToRelative(104f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                reflectiveCurveToRelative(-7.2f, -16f, -16f, -16f)
                lineTo(72f, 208f)
                curveToRelative(-39.8f, 0f, -72f, -32.2f, -72f, -72f)
                reflectiveCurveTo(32.2f, 64f, 72f, 64f)
                lineToRelative(209.6f, 0f)
                curveToRelative(46.7f, 0f, 90.9f, 21.5f, 119.7f, 58.3f)
                lineToRelative(78.4f, 100.1f)
                curveToRelative(20.9f, 26.7f, 32.3f, 59.7f, 32.3f, 93.7f)
                lineTo(512f, 424f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -107.9f)
                curveToRelative(0f, -23.2f, -7.8f, -45.8f, -22.1f, -64.1f)
                lineTo(363.5f, 151.9f)
                curveToRelative(-19.7f, -25.2f, -49.9f, -39.9f, -81.9f, -39.9f)
                lineTo(72f, 112f)
                close()
            }
        }.build()
        return _HandLizard!!
    }

@Suppress("ObjectPropertyName")
private var _HandLizard: ImageVector? = null
