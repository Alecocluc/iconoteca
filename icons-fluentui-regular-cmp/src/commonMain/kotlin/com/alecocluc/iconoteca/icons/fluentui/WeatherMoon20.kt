package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherMoon20: ImageVector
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
                moveTo(15.5f, 13.5f)
                arcTo(6.98f, 6.98f, 0f, false, true, 4f, 14.39f)
                curveToRelative(2.83f, -1.09f, 4.56f, -2.42f, 5.6f, -4.4f)
                curveToRelative(1.04f, -2f, 1.33f, -4.16f, 0.75f, -6.9f)
                arcTo(6.98f, 6.98f, 0f, false, true, 15.5f, 13.5f)
                close()
                moveTo(5.45f, 16.92f)
                arcTo(7.98f, 7.98f, 0f, true, false, 9.88f, 2.04f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, -0.61f, 0.73f)
                curveToRelative(0.69f, 2.82f, 0.43f, 4.88f, -0.55f, 6.76f)
                curveToRelative(-0.94f, 1.78f, -2.55f, 3.03f, -5.55f, 4.1f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, -0.3f, 0.9f)
                arcToRelative(7.95f, 7.95f, 0f, false, false, 2.59f, 2.39f)
                close()
            }
        }.build()
        return _WeatherMoon20!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherMoon20: ImageVector? = null
