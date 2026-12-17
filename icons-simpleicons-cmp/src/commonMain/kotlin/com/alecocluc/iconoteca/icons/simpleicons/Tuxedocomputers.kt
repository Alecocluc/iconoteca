package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Tuxedocomputers: ImageVector
    get() {
        if (_Tuxedocomputers != null) {
            return _Tuxedocomputers!!
        }
        _Tuxedocomputers = ImageVector.Builder(
            name = "Tuxedocomputers",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13.958f, 11.13f)
                lineToRelative(4.597f, 7.444f)
                horizontalLineToRelative(-3.509f)
                lineToRelative(-2.94f, -4.921f)
                lineToRelative(-4.333f, 6.365f)
                lineTo(24f, 19.968f)
                curveToRelative(-0.074f, 0.725f, -0.144f, 1.45f, -0.215f, 2.174f)
                curveToRelative(-12.391f, 0.052f, -7.537f, 0.105f, -19.928f, 0.105f)
                lineToRelative(7.192f, -10.223f)
                lineToRelative(-4.06f, -6.666f)
                horizontalLineToRelative(3.497f)
                lineToRelative(2.386f, 4.096f)
                lineToRelative(3.49f, -5.515f)
                curveTo(5.202f, 3.887f, 11.17f, 3.987f, 0f, 3.963f)
                lineTo(0.223f, 1.8f)
                curveToRelative(12.392f, -0.015f, 7.498f, -0.046f, 19.889f, -0.046f)
                close()
            }
        }.build()
        return _Tuxedocomputers!!
    }

@Suppress("ObjectPropertyName")
private var _Tuxedocomputers: ImageVector? = null
