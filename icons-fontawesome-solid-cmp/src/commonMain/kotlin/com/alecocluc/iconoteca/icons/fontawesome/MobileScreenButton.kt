package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MobileScreenButton: ImageVector
    get() {
        if (_MobileScreenButton != null) {
            return _MobileScreenButton!!
        }
        _MobileScreenButton = ImageVector.Builder(
            name = "MobileScreenButton",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 64f)
                curveTo(16f, 28.7f, 44.7f, 0f, 80f, 0f)
                lineTo(304f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 384f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(80f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(16f, 64f)
                close()
                moveToRelative(64f, 0f)
                lineToRelative(0f, 304f)
                lineToRelative(224f, 0f)
                lineToRelative(0f, -304f)
                lineToRelative(-224f, 0f)
                close()
                moveTo(192f, 472f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                close()
            }
        }.build()
        return _MobileScreenButton!!
    }

@Suppress("ObjectPropertyName")
private var _MobileScreenButton: ImageVector? = null
