package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherMoonOff48: ImageVector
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
                moveTo(33.24f, 35f)
                arcTo(15.5f, 15.5f, 0f, false, true, 10.46f, 34f)
                curveToRelative(6.14f, -2.4f, 9.9f, -5.34f, 12.23f, -9.54f)
                lineTo(33.24f, 35f)
                close()
                moveToRelative(-3.18f, -24.42f)
                arcToRelative(15.5f, 15.5f, 0f, false, true, 6.14f, 20.3f)
                lineToRelative(1.85f, 1.86f)
                arcTo(18f, 18f, 0f, false, false, 23.3f, 6.03f)
                curveToRelative(-0.9f, -0.05f, -1.6f, 0.8f, -1.38f, 1.67f)
                curveToRelative(0.9f, 3.68f, 1.08f, 6.78f, 0.65f, 9.56f)
                lineToRelative(2.12f, 2.12f)
                curveToRelative(0.8f, -3.23f, 0.8f, -6.72f, 0f, -10.7f)
                lineToRelative(0.48f, 0.09f)
                curveToRelative(1.71f, 0.32f, 3.37f, 0.93f, 4.9f, 1.82f)
                close()
            }
        }.build()
        return _WeatherMoonOff48!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherMoonOff48: ImageVector? = null
