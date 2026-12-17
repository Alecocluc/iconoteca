package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PlaneUp: ImageVector
    get() {
        if (_PlaneUp != null) {
            return _PlaneUp!!
        }
        _PlaneUp = ImageVector.Builder(
            name = "PlaneUp",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 24f)
                curveToRelative(0f, -30.9f, 25.1f, -56f, 56f, -56f)
                reflectiveCurveToRelative(56f, 25.1f, 56f, 56f)
                lineToRelative(0f, 127.3f)
                lineToRelative(173.6f, 159.2f)
                curveToRelative(6.6f, 6.1f, 10.4f, 14.6f, 10.4f, 23.6f)
                lineToRelative(0f, 43.7f)
                curveToRelative(0f, 10.9f, -10.7f, 18.6f, -21.1f, 15.2f)
                lineToRelative(-162.9f, -54.3f)
                lineToRelative(0f, 99.7f)
                lineToRelative(66f, 52.8f)
                curveToRelative(3.8f, 3f, 6f, 7.6f, 6f, 12.5f)
                lineToRelative(0f, 19.8f)
                curveToRelative(0f, 10.4f, -9.8f, 18f, -19.9f, 15.5f)
                lineTo(256f, 512f)
                lineTo(147.9f, 539f)
                curveToRelative(-10.1f, 2.5f, -19.9f, -5.1f, -19.9f, -15.5f)
                lineToRelative(0f, -19.8f)
                curveToRelative(0f, -4.9f, 2.2f, -9.5f, 6f, -12.5f)
                lineToRelative(66f, -52.8f)
                lineToRelative(0f, -99.7f)
                lineToRelative(-162.9f, 54.3f)
                curveTo(26.7f, 396.4f, 16f, 388.7f, 16f, 377.8f)
                lineToRelative(0f, -43.7f)
                curveToRelative(0f, -9f, 3.8f, -17.5f, 10.4f, -23.6f)
                lineTo(200f, 151.3f)
                lineTo(200f, 24f)
                close()
            }
        }.build()
        return _PlaneUp!!
    }

@Suppress("ObjectPropertyName")
private var _PlaneUp: ImageVector? = null
