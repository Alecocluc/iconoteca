package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Map: ImageVector
    get() {
        if (_Map != null) {
            return _Map!!
        }
        _Map = ImageVector.Builder(
            name = "Map",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(512f, 48f)
                curveToRelative(0f, -11.1f, -5.7f, -21.4f, -15.2f, -27.2f)
                reflectiveCurveToRelative(-21.2f, -6.4f, -31.1f, -1.4f)
                lineTo(349.5f, 77.5f)
                lineTo(170.1f, 17.6f)
                curveToRelative(-8.1f, -2.7f, -16.8f, -2.1f, -24.4f, 1.7f)
                lineToRelative(-128f, 64f)
                curveTo(6.8f, 88.8f, 0f, 99.9f, 0f, 112f)
                lineTo(0f, 464f)
                curveToRelative(0f, 11.1f, 5.7f, 21.4f, 15.2f, 27.2f)
                reflectiveCurveToRelative(21.2f, 6.4f, 31.1f, 1.4f)
                lineToRelative(116.1f, -58.1f)
                lineToRelative(179.4f, 59.8f)
                curveToRelative(8.1f, 2.7f, 16.8f, 2.1f, 24.4f, -1.7f)
                lineToRelative(128f, -64f)
                curveToRelative(10.8f, -5.4f, 17.7f, -16.5f, 17.7f, -28.6f)
                lineToRelative(0f, -352f)
                close()
                moveTo(192f, 376.9f)
                lineToRelative(0f, -284.5f)
                lineToRelative(128f, 42.7f)
                lineToRelative(0f, 284.5f)
                lineToRelative(-128f, -42.7f)
                close()
            }
        }.build()
        return _Map!!
    }

@Suppress("ObjectPropertyName")
private var _Map: ImageVector? = null
