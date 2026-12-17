package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherMoonOff20: ImageVector
    get() {
        if (_WeatherMoonOff20 != null) {
            return _WeatherMoonOff20!!
        }
        _WeatherMoonOff20 = ImageVector.Builder(
            name = "WeatherMoonOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(6.6f, 6.61f)
                lineToRelative(-0.03f, 0.07f)
                curveToRelative(-0.94f, 1.78f, -2.55f, 3.03f, -5.55f, 4.1f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, -0.3f, 0.9f)
                arcToRelative(7.98f, 7.98f, 0f, false, false, 12.14f, 1.19f)
                lineToRelative(2.14f, 2.13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-2.16f, -2.17f)
                lineToRelative(-6.5f, -6.5f)
                lineToRelative(-6.34f, -6.33f)
                close()
                moveTo(16.35f, 14f)
                lineToRelative(-0.08f, 0.15f)
                lineToRelative(-6.78f, -6.78f)
                curveToRelative(0.27f, -1.32f, 0.21f, -2.8f, -0.22f, -4.6f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, 0.61f, -0.73f)
                arcTo(7.98f, 7.98f, 0f, false, true, 16.36f, 14f)
                close()
            }
        }.build()
        return _WeatherMoonOff20!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherMoonOff20: ImageVector? = null
