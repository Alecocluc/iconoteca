package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherHumidity16: ImageVector
    get() {
        if (_WeatherHumidity16 != null) {
            return _WeatherHumidity16!!
        }
        _WeatherHumidity16 = ImageVector.Builder(
            name = "WeatherHumidity16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.75f, 14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(3.5f)
                close()
                moveToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(7.5f)
                close()
                moveToRelative(0.75f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(0f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(9f)
                close()
                moveTo(7.65f, 1.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                curveToRelative(0.27f, 0.26f, 1.41f, 1.45f, 2.5f, 3f)
                curveToRelative(0.59f, 0.84f, 1.18f, 1.83f, 1.6f, 2.85f)
                horizontalLineToRelative(-8.9f)
                curveToRelative(0.42f, -1.02f, 1.01f, -2f, 1.6f, -2.85f)
                arcToRelative(24.32f, 24.32f, 0f, false, true, 2.5f, -3f)
                close()
            }
        }.build()
        return _WeatherHumidity16!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherHumidity16: ImageVector? = null
