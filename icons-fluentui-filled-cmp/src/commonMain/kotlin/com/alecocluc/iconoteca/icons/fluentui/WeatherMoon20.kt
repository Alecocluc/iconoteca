package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherMoon20: ImageVector
    get() {
        if (_WeatherMoon20 != null) {
            return _WeatherMoon20!!
        }
        _WeatherMoon20 = ImageVector.Builder(
            name = "WeatherMoon20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.36f, 14f)
                arcToRelative(7.98f, 7.98f, 0f, false, true, -13.48f, 0.54f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, 0.29f, -0.9f)
                curveToRelative(3f, -1.08f, 4.61f, -2.33f, 5.55f, -4.11f)
                curveToRelative(0.98f, -1.88f, 1.24f, -3.94f, 0.55f, -6.76f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, 0.61f, -0.73f)
                arcTo(7.98f, 7.98f, 0f, false, true, 16.36f, 14f)
                close()
            }
        }.build()
        return _WeatherMoon20!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherMoon20: ImageVector? = null
