package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Plane: ImageVector
    get() {
        if (_Plane != null) {
            return _Plane!!
        }
        _Plane = ImageVector.Builder(
            name = "Plane",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(520f, 200f)
                curveToRelative(30.9f, 0f, 56f, 25.1f, 56f, 56f)
                reflectiveCurveToRelative(-25.1f, 56f, -56f, 56f)
                lineToRelative(-127.3f, 0f)
                lineToRelative(-159.2f, 173.6f)
                curveToRelative(-6.1f, 6.6f, -14.6f, 10.4f, -23.6f, 10.4f)
                lineToRelative(-43.7f, 0f)
                curveToRelative(-10.9f, 0f, -18.6f, -10.7f, -15.2f, -21.1f)
                lineToRelative(54.3f, -162.9f)
                lineToRelative(-99.7f, 0f)
                lineToRelative(-52.8f, 66f)
                curveToRelative(-3f, 3.8f, -7.6f, 6f, -12.5f, 6f)
                lineToRelative(-19.8f, 0f)
                curveToRelative(-10.4f, 0f, -18f, -9.8f, -15.5f, -19.9f)
                lineTo(32f, 256f)
                lineTo(5f, 147.9f)
                curveTo(2.4f, 137.8f, 10.1f, 128f, 20.5f, 128f)
                lineToRelative(19.8f, 0f)
                curveToRelative(4.9f, 0f, 9.5f, 2.2f, 12.5f, 6f)
                lineToRelative(52.8f, 66f)
                lineToRelative(99.7f, 0f)
                lineToRelative(-54.3f, -162.9f)
                curveTo(147.6f, 26.7f, 155.3f, 16f, 166.2f, 16f)
                lineToRelative(43.7f, 0f)
                curveToRelative(9f, 0f, 17.5f, 3.8f, 23.6f, 10.4f)
                lineTo(392.7f, 200f)
                lineTo(520f, 200f)
                close()
            }
        }.build()
        return _Plane!!
    }

@Suppress("ObjectPropertyName")
private var _Plane: ImageVector? = null
