package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherMoon28: ImageVector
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
                moveTo(13.82f, 2.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.15f, 0.67f)
                curveToRelative(0.65f, 2.6f, 1.1f, 6.52f, -0.61f, 9.95f)
                arcToRelative(9.79f, 9.79f, 0f, false, true, -4.17f, 4f)
                arcToRelative(22.06f, 22.06f, 0f, false, true, -5.32f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.47f, 1.1f)
                arcTo(12f, 12f, 0f, true, false, 14.46f, 2.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.64f, 0.26f)
                close()
                moveToRelative(1.54f, 1.37f)
                arcTo(10.5f, 10.5f, 0f, true, true, 4.94f, 20.1f)
                arcToRelative(22.45f, 22.45f, 0f, false, false, 4.68f, -1.88f)
                arcToRelative(11.27f, 11.27f, 0f, false, false, 4.78f, -4.64f)
                curveToRelative(1.72f, -3.44f, 1.5f, -7.21f, 0.96f, -9.92f)
                close()
            }
        }.build()
        return _WeatherMoon28!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherMoon28: ImageVector? = null
