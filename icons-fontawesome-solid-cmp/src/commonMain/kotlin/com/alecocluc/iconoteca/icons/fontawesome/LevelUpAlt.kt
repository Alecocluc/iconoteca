package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.LevelUpAlt: ImageVector
    get() {
        if (_LevelUpAlt != null) {
            return _LevelUpAlt!!
        }
        _LevelUpAlt = ImageVector.Builder(
            name = "LevelUpAlt",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(169.4f, 9.4f)
                curveToRelative(12.5f, -12.5f, 32.8f, -12.5f, 45.3f, 0f)
                lineToRelative(128f, 128f)
                curveToRelative(9.2f, 9.2f, 11.9f, 22.9f, 6.9f, 34.9f)
                reflectiveCurveTo(332.9f, 192f, 320f, 192f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, 160f)
                curveToRelative(0f, 88.4f, -71.6f, 160f, -160f, 160f)
                lineToRelative(-64f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(64f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -160f)
                lineToRelative(-64f, 0f)
                curveToRelative(-12.9f, 0f, -24.6f, -7.8f, -29.6f, -19.8f)
                reflectiveCurveToRelative(-2.2f, -25.7f, 6.9f, -34.9f)
                lineToRelative(128f, -128f)
                close()
            }
        }.build()
        return _LevelUpAlt!!
    }

@Suppress("ObjectPropertyName")
private var _LevelUpAlt: ImageVector? = null
