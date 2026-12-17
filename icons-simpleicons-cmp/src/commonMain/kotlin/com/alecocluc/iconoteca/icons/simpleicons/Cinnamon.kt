package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Cinnamon: ImageVector
    get() {
        if (_Cinnamon != null) {
            return _Cinnamon!!
        }
        _Cinnamon = ImageVector.Builder(
            name = "Cinnamon",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.373f, 0f, 0f, 5.373f, 0f, 12f)
                curveToRelative(0f, 6.628f, 5.373f, 12f, 12f, 12f)
                curveToRelative(6.628f, 0f, 12f, -5.372f, 12f, -12f)
                curveToRelative(0f, -6.627f, -5.372f, -12f, -12f, -12f)
                close()
                moveToRelative(0f, 2.045f)
                curveToRelative(5.498f, 0f, 9.955f, 4.457f, 9.955f, 9.955f)
                curveToRelative(0f, 0.844f, -0.116f, 1.66f, -0.314f, 2.443f)
                lineToRelative(-4.735f, -5.26f)
                lineToRelative(-6.054f, 6.887f)
                lineToRelative(2.921f, -5.844f)
                lineToRelative(-1.46f, -2.609f)
                lineToRelative(-8.604f, 9.889f)
                arcTo(9.908f, 9.908f, 0f, false, true, 2.045f, 12f)
                curveToRelative(0f, -5.498f, 4.457f, -9.955f, 9.955f, -9.955f)
                close()
            }
        }.build()
        return _Cinnamon!!
    }

@Suppress("ObjectPropertyName")
private var _Cinnamon: ImageVector? = null
