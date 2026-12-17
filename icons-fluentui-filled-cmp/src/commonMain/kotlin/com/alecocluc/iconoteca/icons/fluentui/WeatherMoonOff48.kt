package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherMoonOff48: ImageVector
    get() {
        if (_WeatherMoonOff48 != null) {
            return _WeatherMoonOff48!!
        }
        _WeatherMoonOff48 = ImageVector.Builder(
            name = "WeatherMoonOff48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.38f, 4.62f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.76f, 1.76f)
                lineTo(20.84f, 22.6f)
                lineToRelative(-0.17f, 0.33f)
                curveToRelative(-2.1f, 4.02f, -5.74f, 6.84f, -12.52f, 9.26f)
                curveToRelative(-0.83f, 0.3f, -1.16f, 1.31f, -0.66f, 2.04f)
                arcToRelative(18f, 18f, 0f, false, false, 27.52f, 2.55f)
                lineToRelative(6.6f, 6.6f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.77f, -1.76f)
                lineToRelative(-37f, -37f)
                close()
                moveToRelative(24.93f, 3.8f)
                arcToRelative(18f, 18f, 0f, false, true, 6.74f, 24.33f)
                lineToRelative(-15.49f, -15.5f)
                curveToRelative(0.43f, -2.77f, 0.25f, -5.87f, -0.65f, -9.55f)
                arcToRelative(1.35f, 1.35f, 0f, false, true, 1.38f, -1.67f)
                curveToRelative(2.8f, 0.15f, 5.54f, 0.96f, 8.02f, 2.4f)
                close()
            }
        }.build()
        return _WeatherMoonOff48!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherMoonOff48: ImageVector? = null
