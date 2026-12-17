package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherMoon28: ImageVector
    get() {
        if (_WeatherMoon28 != null) {
            return _WeatherMoon28!!
        }
        _WeatherMoon28 = ImageVector.Builder(
            name = "WeatherMoon28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.67f, 2.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.79f, -0.93f)
                arcTo(12f, 12f, 0f, true, true, 3.1f, 20.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.47f, -1.1f)
                curveToRelative(1.6f, -0.4f, 3.55f, -1.03f, 5.32f, -2.01f)
                arcToRelative(9.79f, 9.79f, 0f, false, false, 4.17f, -4f)
                curveToRelative(1.71f, -3.43f, 1.26f, -7.35f, 0.6f, -9.95f)
                close()
            }
        }.build()
        return _WeatherMoon28!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherMoon28: ImageVector? = null
