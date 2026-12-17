package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Ruler: ImageVector
    get() {
        if (_Ruler != null) {
            return _Ruler!!
        }
        _Ruler = ImageVector.Builder(
            name = "Ruler",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(209.1f, 516.2f)
                curveToRelative(-18.7f, 18.7f, -49.1f, 18.7f, -67.9f, 0f)
                lineTo(28.1f, 403.1f)
                curveToRelative(-18.7f, -18.7f, -18.7f, -49.1f, 0f, -67.9f)
                lineToRelative(17f, -17f)
                lineToRelative(73.5f, 73.5f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(-73.5f, -73.5f)
                lineToRelative(33.9f, -33.9f)
                lineToRelative(50.9f, 50.9f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(-50.9f, -50.9f)
                lineToRelative(33.9f, -33.9f)
                lineToRelative(73.5f, 73.5f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(-73.5f, -73.5f)
                lineToRelative(33.9f, -33.9f)
                lineToRelative(50.9f, 50.9f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(-50.9f, -50.9f)
                lineToRelative(33.9f, -33.9f)
                lineToRelative(73.5f, 73.5f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(-73.5f, -73.5f)
                lineToRelative(17f, -17f)
                curveToRelative(18.7f, -18.7f, 49.1f, -18.7f, 67.9f, 0f)
                lineTo(548.5f, 108.9f)
                curveToRelative(18.7f, 18.7f, 18.7f, 49.1f, 0f, 67.9f)
                lineTo(209.1f, 516.2f)
                close()
            }
        }.build()
        return _Ruler!!
    }

@Suppress("ObjectPropertyName")
private var _Ruler: ImageVector? = null
