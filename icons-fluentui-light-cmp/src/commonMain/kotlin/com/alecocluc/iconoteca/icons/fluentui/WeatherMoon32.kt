package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.WeatherMoon32: ImageVector
    get() {
        if (_WeatherMoon32 != null) {
            return _WeatherMoon32!!
        }
        _WeatherMoon32 = ImageVector.Builder(
            name = "WeatherMoon32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.23f, 3.29f)
                arcToRelative(0.4f, 0.4f, 0f, false, true, 0.39f, -0.19f)
                arcTo(13f, 13f, 0f, true, true, 3.48f, 22f)
                horizontalLineToRelative(0.02f)
                arcTo(13.5f, 13.5f, 0f, false, false, 16.17f, 3.84f)
                arcToRelative(0.62f, 0.62f, 0f, false, true, 0.06f, -0.55f)
                close()
                moveTo(3.5f, 21f)
                curveToRelative(-0.7f, 0f, -1.3f, 0.74f, -0.92f, 1.46f)
                arcTo(14f, 14f, 0f, true, false, 16.74f, 2.11f)
                arcToRelative(1.4f, 1.4f, 0f, false, false, -1.34f, 0.62f)
                curveToRelative(-0.27f, 0.4f, -0.36f, 0.95f, -0.17f, 1.45f)
                arcTo(12.5f, 12.5f, 0f, false, true, 3.5f, 21f)
                close()
            }
        }.build()
        return _WeatherMoon32!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherMoon32: ImageVector? = null
