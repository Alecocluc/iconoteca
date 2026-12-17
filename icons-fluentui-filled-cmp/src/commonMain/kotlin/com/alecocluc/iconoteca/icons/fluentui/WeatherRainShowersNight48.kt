package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherRainShowersNight48: ImageVector
    get() {
        if (_WeatherRainShowersNight48 != null) {
            return _WeatherRainShowersNight48!!
        }
        _WeatherRainShowersNight48 = ImageVector.Builder(
            name = "WeatherRainShowersNight48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26f, 12f)
                curveToRelative(6.34f, 0f, 9.93f, 4.2f, 10.46f, 9.26f)
                horizontalLineToRelative(0.16f)
                arcToRelative(7.37f, 7.37f, 0f, true, true, 0f, 14.73f)
                horizontalLineToRelative(-0.07f)
                lineToRelative(-4.3f, 7.16f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -3.08f, -1.66f)
                lineToRelative(0.08f, -0.14f)
                lineToRelative(3.21f, -5.36f)
                horizontalLineToRelative(-3.91f)
                lineToRelative(-4.3f, 7.16f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -3.08f, -1.66f)
                lineToRelative(0.08f, -0.14f)
                lineToRelative(3.21f, -5.36f)
                horizontalLineToRelative(-3.91f)
                lineToRelative(-4.3f, 7.16f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -3.08f, -1.66f)
                lineToRelative(0.08f, -0.14f)
                lineToRelative(3.21f, -5.36f)
                horizontalLineTo(15.4f)
                arcToRelative(7.37f, 7.37f, 0f, true, true, 0f, -14.73f)
                horizontalLineToRelative(0.16f)
                curveTo(16.07f, 16.16f, 19.66f, 12f, 26f, 12f)
                close()
                moveTo(13.18f, 4f)
                arcToRelative(10.12f, 10.12f, 0f, false, true, 8.94f, 6.54f)
                arcToRelative(11.46f, 11.46f, 0f, false, false, -8.03f, 8.05f)
                lineToRelative(-0.09f, 0.33f)
                lineToRelative(-0.11f, 0.48f)
                lineToRelative(-0.42f, 0.08f)
                arcToRelative(9.35f, 9.35f, 0f, false, false, -5.61f, 3.63f)
                lineToRelative(-0.31f, -0.17f)
                arcToRelative(10.12f, 10.12f, 0f, false, true, -3.28f, -3.03f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 17.64f)
                curveToRelative(3.28f, -1.17f, 5.05f, -2.5f, 6.06f, -4.43f)
                curveToRelative(1.1f, -2.1f, 1.31f, -4.35f, 0.58f, -7.35f)
                arcTo(1.5f, 1.5f, 0f, false, true, 13.18f, 4f)
                close()
            }
        }.build()
        return _WeatherRainShowersNight48!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherRainShowersNight48: ImageVector? = null
