package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherMoon16: ImageVector
    get() {
        if (_WeatherMoon16 != null) {
            return _WeatherMoon16!!
        }
        _WeatherMoon16 = ImageVector.Builder(
            name = "WeatherMoon16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, true, true, -6.46f, 9.7f)
                arcTo(0.5f, 0.5f, 0f, false, true, 2f, 10f)
                arcToRelative(6f, 6f, 0f, false, false, 5.53f, -8.3f)
                arcTo(0.5f, 0.5f, 0f, false, true, 8f, 1f)
                close()
                moveToRelative(0.72f, 1.04f)
                arcToRelative(6.99f, 6.99f, 0f, false, true, -5.94f, 8.92f)
                arcToRelative(6f, 6f, 0f, true, false, 5.94f, -8.92f)
                close()
            }
        }.build()
        return _WeatherMoon16!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherMoon16: ImageVector? = null
