package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherMoon24: ImageVector
    get() {
        if (_WeatherMoon24 != null) {
            return _WeatherMoon24!!
        }
        _WeatherMoon24 = ImageVector.Builder(
            name = "WeatherMoon24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.03f, 17f)
                arcToRelative(10f, 10f, 0f, false, true, -16.9f, 0.68f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.36f, -1.13f)
                curveToRelative(3.77f, -1.35f, 5.79f, -2.91f, 6.96f, -5.15f)
                curveToRelative(1.23f, -2.35f, 1.55f, -4.93f, 0.69f, -8.46f)
                arcTo(0.75f, 0.75f, 0f, false, true, 11.9f, 2f)
                arcTo(10f, 10f, 0f, false, true, 20.03f, 17f)
                close()
                moveToRelative(-8.25f, -4.9f)
                curveToRelative(-1.25f, 2.39f, -3.31f, 4.1f, -6.82f, 5.5f)
                arcToRelative(8.49f, 8.49f, 0f, false, false, 13.77f, -1.35f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, -5.9f, -12.63f)
                curveToRelative(0.64f, 3.39f, 0.22f, 6.05f, -1.05f, 8.48f)
                close()
            }
        }.build()
        return _WeatherMoon24!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherMoon24: ImageVector? = null
