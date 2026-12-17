package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherMoon32: ImageVector
    get() {
        if (_WeatherMoon32 != null) {
            return _WeatherMoon32!!
        }
        _WeatherMoon32 = ImageVector.Builder(
            name = "WeatherMoon32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 22.96f)
                curveTo(2.31f, 22.03f, 3.06f, 21f, 4f, 21f)
                arcTo(12f, 12f, 0f, false, false, 15.3f, 4.93f)
                curveToRelative(-0.25f, -0.68f, -0.13f, -1.4f, 0.25f, -1.93f)
                arcToRelative(1.88f, 1.88f, 0f, false, true, 1.88f, -0.79f)
                arcTo(14f, 14f, 0f, true, true, 2.85f, 22.96f)
                close()
            }
        }.build()
        return _WeatherMoon32!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherMoon32: ImageVector? = null
