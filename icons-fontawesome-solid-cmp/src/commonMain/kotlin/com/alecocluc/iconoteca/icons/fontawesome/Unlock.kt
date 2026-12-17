package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Unlock: ImageVector
    get() {
        if (_Unlock != null) {
            return _Unlock!!
        }
        _Unlock = ImageVector.Builder(
            name = "Unlock",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 96f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                curveToRelative(31.7f, 0f, 58f, 23f, 63.1f, 53.3f)
                curveToRelative(2.9f, 17.4f, 19.4f, 29.2f, 36.9f, 26.3f)
                reflectiveCurveToRelative(29.2f, -19.4f, 26.3f, -36.9f)
                curveTo(308.1f, 14.1f, 255.5f, -32f, 192f, -32f)
                curveTo(121.3f, -32f, 64f, 25.3f, 64f, 96f)
                lineToRelative(0f, 64f)
                curveToRelative(-35.3f, 0f, -64f, 28.7f, -64f, 64f)
                lineTo(0f, 448f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(256f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -224f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineToRelative(-192f, 0f)
                lineToRelative(0f, -64f)
                close()
            }
        }.build()
        return _Unlock!!
    }

@Suppress("ObjectPropertyName")
private var _Unlock: ImageVector? = null
