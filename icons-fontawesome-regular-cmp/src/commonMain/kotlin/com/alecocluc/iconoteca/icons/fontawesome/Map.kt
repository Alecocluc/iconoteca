package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.Map: ImageVector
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
                curveToRelative(0f, -8.3f, -4.3f, -16f, -11.3f, -20.4f)
                reflectiveCurveToRelative(-15.9f, -4.8f, -23.3f, -1.1f)
                lineTo(352.5f, 88.1f)
                lineTo(180f, 29.4f)
                curveToRelative(-13.7f, -4.7f, -28.7f, -3.8f, -41.9f, 2.3f)
                lineTo(13.8f, 90.3f)
                curveTo(5.4f, 94.2f, 0f, 102.7f, 0f, 112f)
                lineTo(0f, 464f)
                curveToRelative(0f, 8.2f, 4.2f, 15.9f, 11.1f, 20.3f)
                reflectiveCurveToRelative(15.6f, 4.9f, 23.1f, 1.4f)
                lineToRelative(127.3f, -59.9f)
                lineToRelative(170.7f, 56.9f)
                curveToRelative(13.7f, 4.6f, 28.5f, 3.7f, 41.6f, -2.5f)
                lineToRelative(124.4f, -58.5f)
                curveToRelative(8.4f, -4f, 13.8f, -12.4f, 13.8f, -21.7f)
                lineToRelative(0f, -352f)
                close()
                moveTo(144f, 82.1f)
                lineToRelative(0f, 299f)
                lineToRelative(-96f, 45.2f)
                lineToRelative(0f, -299f)
                lineToRelative(96f, -45.2f)
                close()
                moveToRelative(48f, 303.3f)
                lineToRelative(0f, -301.1f)
                lineToRelative(128f, 43.5f)
                lineToRelative(0f, 300.3f)
                lineToRelative(-128f, -42.7f)
                close()
                moveTo(368f, 134f)
                lineToRelative(96f, -47.4f)
                lineToRelative(0f, 298.2f)
                lineToRelative(-96f, 45.2f)
                lineToRelative(0f, -296f)
                close()
            }
        }.build()
        return _Map!!
    }

@Suppress("ObjectPropertyName")
private var _Map: ImageVector? = null
