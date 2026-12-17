package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.UserCircle: ImageVector
    get() {
        if (_UserCircle != null) {
            return _UserCircle!!
        }
        _UserCircle = ImageVector.Builder(
            name = "UserCircle",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(399f, 384.2f)
                curveTo(376.9f, 345.8f, 335.4f, 320f, 288f, 320f)
                lineToRelative(-64f, 0f)
                curveToRelative(-47.4f, 0f, -88.9f, 25.8f, -111f, 64.2f)
                curveToRelative(35.2f, 39.2f, 86.2f, 63.8f, 143f, 63.8f)
                reflectiveCurveToRelative(107.8f, -24.7f, 143f, -63.8f)
                close()
                moveTo(0f, 256f)
                arcToRelative(256f, 256f, 0f, true, true, 512f, 0f)
                arcToRelative(256f, 256f, 0f, true, true, -512f, 0f)
                close()
                moveToRelative(256f, 16f)
                arcToRelative(72f, 72f, 0f, true, false, 0f, -144f)
                arcToRelative(72f, 72f, 0f, true, false, 0f, 144f)
                close()
            }
        }.build()
        return _UserCircle!!
    }

@Suppress("ObjectPropertyName")
private var _UserCircle: ImageVector? = null
