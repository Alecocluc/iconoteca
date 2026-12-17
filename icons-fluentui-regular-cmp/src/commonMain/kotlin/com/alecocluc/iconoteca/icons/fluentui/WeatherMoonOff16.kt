package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherMoonOff16: ImageVector
    get() {
        if (_WeatherMoonOff16 != null) {
            return _WeatherMoonOff16!!
        }
        _WeatherMoonOff16 = ImageVector.Builder(
            name = "WeatherMoonOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.15f, 1.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(13f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineToRelative(-1.57f, -1.56f)
                arcToRelative(7f, 7f, 0f, false, true, -11.04f, -2.6f)
                arcTo(0.5f, 0.5f, 0f, false, true, 2f, 10f)
                curveTo(4f, 10f, 5.75f, 9.04f, 6.84f, 7.55f)
                lineToRelative(-5.7f, -5.69f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveToRelative(6.4f, 7.1f)
                arcToRelative(6.99f, 6.99f, 0f, false, true, -4.77f, 2.7f)
                arcToRelative(6f, 6f, 0f, false, false, 9.1f, 1.63f)
                lineTo(7.54f, 8.26f)
                close()
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, false, true, 5.9f, 10.77f)
                lineToRelative(-0.73f, -0.72f)
                arcToRelative(6f, 6f, 0f, false, false, -4.45f, -9f)
                arcToRelative(6.99f, 6.99f, 0f, false, true, -0.16f, 4.4f)
                lineToRelative(-0.79f, -0.8f)
                arcToRelative(6f, 6f, 0f, false, false, -0.23f, -3.96f)
                arcTo(0.5f, 0.5f, 0f, false, true, 8f, 1f)
                close()
            }
        }.build()
        return _WeatherMoonOff16!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherMoonOff16: ImageVector? = null
