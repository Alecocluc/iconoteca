package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Z: ImageVector
    get() {
        if (_Z != null) {
            return _Z!!
        }
        _Z = ImageVector.Builder(
            name = "Z",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 64f)
                curveTo(0f, 46.3f, 14.3f, 32f, 32f, 32f)
                lineToRelative(320f, 0f)
                curveToRelative(12.4f, 0f, 23.7f, 7.2f, 29f, 18.4f)
                reflectiveCurveToRelative(3.6f, 24.5f, -4.4f, 34.1f)
                lineTo(100.3f, 416f)
                lineTo(352f, 416f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineTo(32f, 480f)
                curveToRelative(-12.4f, 0f, -23.7f, -7.2f, -29f, -18.4f)
                reflectiveCurveToRelative(-3.6f, -24.5f, 4.4f, -34.1f)
                lineTo(283.7f, 96f)
                lineTo(32f, 96f)
                curveTo(14.3f, 96f, 0f, 81.7f, 0f, 64f)
                close()
            }
        }.build()
        return _Z!!
    }

@Suppress("ObjectPropertyName")
private var _Z: ImageVector? = null
