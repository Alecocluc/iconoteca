package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherMoon48: ImageVector
    get() {
        if (_WeatherMoon48 != null) {
            return _WeatherMoon48!!
        }
        _WeatherMoon48 = ImageVector.Builder(
            name = "WeatherMoon48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(37.9f, 33f)
                arcToRelative(18f, 18f, 0f, false, true, -30.4f, 1.23f)
                curveToRelative(-0.51f, -0.73f, -0.18f, -1.74f, 0.65f, -2.04f)
                curveToRelative(6.78f, -2.42f, 10.41f, -5.24f, 12.52f, -9.26f)
                curveToRelative(2.22f, -4.23f, 2.79f, -8.87f, 1.24f, -15.23f)
                arcToRelative(1.35f, 1.35f, 0f, false, true, 1.38f, -1.67f)
                arcTo(18f, 18f, 0f, false, true, 37.9f, 33.01f)
                close()
                moveToRelative(-15.02f, -8.9f)
                curveToRelative(-2.3f, 4.39f, -6.1f, 7.42f, -12.42f, 9.9f)
                arcToRelative(15.5f, 15.5f, 0f, true, false, 14.7f, -25.23f)
                lineToRelative(-0.47f, -0.08f)
                curveToRelative(1.2f, 5.97f, 0.59f, 10.83f, -1.8f, 15.4f)
                close()
            }
        }.build()
        return _WeatherMoon48!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherMoon48: ImageVector? = null
