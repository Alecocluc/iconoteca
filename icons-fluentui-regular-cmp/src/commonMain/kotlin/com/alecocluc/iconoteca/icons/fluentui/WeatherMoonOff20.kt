package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherMoonOff20: ImageVector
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
                arcToRelative(9.1f, 9.1f, 0f, false, true, -0.03f, 0.07f)
                curveToRelative(-0.94f, 1.78f, -2.55f, 3.03f, -5.55f, 4.1f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, -0.3f, 0.9f)
                arcToRelative(7.98f, 7.98f, 0f, false, false, 12.14f, 1.19f)
                lineToRelative(2.14f, 2.13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-2.16f, -2.17f)
                lineToRelative(-0.71f, -0.71f)
                lineToRelative(-5.03f, -5.02f)
                lineToRelative(-0.77f, -0.77f)
                lineToRelative(-6.33f, -6.33f)
                close()
                moveToRelative(11.46f, 12.87f)
                arcToRelative(6.98f, 6.98f, 0f, false, true, -10.3f, -0.63f)
                curveToRelative(2.73f, -1.05f, 4.44f, -2.33f, 5.48f, -4.2f)
                lineToRelative(4.82f, 4.83f)
                close()
                moveTo(12.94f, 3.96f)
                arcToRelative(6.98f, 6.98f, 0f, false, true, 2.6f, 9.46f)
                lineToRelative(0.73f, 0.73f)
                lineToRelative(0.09f, -0.15f)
                arcTo(7.98f, 7.98f, 0f, false, false, 9.88f, 2.04f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, -0.61f, 0.73f)
                curveToRelative(0.43f, 1.8f, 0.5f, 3.28f, 0.22f, 4.6f)
                lineToRelative(0.83f, 0.83f)
                curveToRelative(0.43f, -1.51f, 0.45f, -3.17f, 0.04f, -5.12f)
                curveToRelative(0.9f, 0.12f, 1.77f, 0.42f, 2.58f, 0.88f)
                close()
            }
        }.build()
        return _WeatherMoonOff20!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherMoonOff20: ImageVector? = null
