package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherMoonOff28: ImageVector
    get() {
        if (_WeatherMoonOff28 != null) {
            return _WeatherMoonOff28!!
        }
        _WeatherMoonOff28 = ImageVector.Builder(
            name = "WeatherMoonOff28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(10.4f, 10.4f)
                curveToRelative(-0.9f, 1.34f, -2.23f, 2.4f, -3.73f, 3.24f)
                arcToRelative(22.06f, 22.06f, 0f, false, true, -5.32f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.47f, 1.1f)
                arcToRelative(12f, 12f, 0f, false, false, 18.6f, 2.73f)
                lineToRelative(3.02f, 3.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(10.6f, 8.47f)
                lineToRelative(9.73f, 9.74f)
                arcToRelative(12f, 12f, 0f, false, false, -9.16f, -18.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.78f, 0.94f)
                curveToRelative(0.51f, 2.05f, 0.9f, 4.92f, 0.2f, 7.72f)
                close()
            }
        }.build()
        return _WeatherMoonOff28!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherMoonOff28: ImageVector? = null
