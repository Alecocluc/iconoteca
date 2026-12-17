package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.LevelDownAlt: ImageVector
    get() {
        if (_LevelDownAlt != null) {
            return _LevelDownAlt!!
        }
        _LevelDownAlt = ImageVector.Builder(
            name = "LevelDownAlt",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(169.4f, 502.6f)
                curveToRelative(12.5f, 12.5f, 32.8f, 12.5f, 45.3f, 0f)
                lineToRelative(128f, -128f)
                curveToRelative(9.2f, -9.2f, 11.9f, -22.9f, 6.9f, -34.9f)
                reflectiveCurveTo(332.9f, 320f, 320f, 320f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -160f)
                curveTo(256f, 71.6f, 184.4f, 0f, 96f, 0f)
                lineTo(32f, 0f)
                curveTo(14.3f, 0f, 0f, 14.3f, 0f, 32f)
                lineTo(0f, 96f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(64f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 160f)
                lineToRelative(-64f, 0f)
                curveToRelative(-12.9f, 0f, -24.6f, 7.8f, -29.6f, 19.8f)
                reflectiveCurveToRelative(-2.2f, 25.7f, 6.9f, 34.9f)
                lineToRelative(128f, 128f)
                close()
            }
        }.build()
        return _LevelDownAlt!!
    }

@Suppress("ObjectPropertyName")
private var _LevelDownAlt: ImageVector? = null
