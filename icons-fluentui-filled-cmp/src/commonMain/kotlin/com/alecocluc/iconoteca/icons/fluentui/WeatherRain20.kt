package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherRain20: ImageVector
    get() {
        if (_WeatherRain20 != null) {
            return _WeatherRain20!!
        }
        _WeatherRain20 = ImageVector.Builder(
            name = "WeatherRain20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.02f, 4.02f)
                curveToRelative(2.46f, 0f, 3.86f, 1.57f, 4.06f, 3.47f)
                horizontalLineToRelative(0.06f)
                arcToRelative(2.82f, 2.82f, 0f, false, true, 2.88f, 2.76f)
                arcToRelative(2.82f, 2.82f, 0f, false, true, -2.88f, 2.77f)
                horizontalLineToRelative(-0.71f)
                lineToRelative(-0.01f, 0.02f)
                lineToRelative(-1.49f, 2.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.91f, -0.39f)
                lineToRelative(0.04f, -0.08f)
                lineToRelative(1.23f, -2.25f)
                horizontalLineToRelative(-1.85f)
                lineToRelative(-0.01f, 0.02f)
                lineToRelative(-1.49f, 2.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.9f, -0.39f)
                lineToRelative(0.03f, -0.08f)
                lineToRelative(1.23f, -2.25f)
                horizontalLineTo(7.43f)
                lineToRelative(-1.48f, 2.73f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, 0.23f)
                lineToRelative(-0.08f, -0.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.24f, -0.6f)
                lineToRelative(0.04f, -0.08f)
                lineToRelative(1.22f, -2.25f)
                horizontalLineToRelative(-0.4f)
                arcToRelative(2.82f, 2.82f, 0f, false, true, -2.87f, -2.77f)
                curveToRelative(0f, -1.46f, 1.19f, -2.67f, 2.7f, -2.75f)
                horizontalLineToRelative(0.23f)
                curveToRelative(0.2f, -1.92f, 1.6f, -3.48f, 4.07f, -3.48f)
                close()
            }
        }.build()
        return _WeatherRain20!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherRain20: ImageVector? = null
