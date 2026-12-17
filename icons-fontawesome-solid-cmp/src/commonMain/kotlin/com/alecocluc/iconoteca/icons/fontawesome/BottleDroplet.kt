package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BottleDroplet: ImageVector
    get() {
        if (_BottleDroplet != null) {
            return _BottleDroplet!!
        }
        _BottleDroplet = ImageVector.Builder(
            name = "BottleDroplet",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 0f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(96f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(0f, 103.3f)
                curveToRelative(64.9f, 20.4f, 112f, 81f, 112f, 152.7f)
                lineToRelative(0f, 192f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 544f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 288f)
                curveToRelative(0f, -71.6f, 47.1f, -132.3f, 112f, -152.7f)
                lineTo(112f, 32f)
                curveTo(94.3f, 32f, 80f, 17.7f, 80f, 0f)
                close()
                moveToRelative(80f, 416f)
                curveToRelative(35.3f, 0f, 64f, -32.4f, 64f, -64f)
                curveToRelative(0f, -21.2f, -28.9f, -64.5f, -47.9f, -90.6f)
                curveToRelative(-8.1f, -11.1f, -24.2f, -11.1f, -32.3f, 0f)
                curveToRelative(-19f, 26.1f, -47.9f, 69.4f, -47.9f, 90.6f)
                curveToRelative(0f, 31.6f, 28.7f, 64f, 64f, 64f)
                close()
            }
        }.build()
        return _BottleDroplet!!
    }

@Suppress("ObjectPropertyName")
private var _BottleDroplet: ImageVector? = null
