package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherRain48: ImageVector
    get() {
        if (_WeatherRain48 != null) {
            return _WeatherRain48!!
        }
        _WeatherRain48 = ImageVector.Builder(
            name = "WeatherRain48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 7f)
                curveToRelative(6.34f, 0f, 9.93f, 4.2f, 10.45f, 9.26f)
                horizontalLineToRelative(0.16f)
                arcToRelative(7.37f, 7.37f, 0f, true, true, 0f, 14.73f)
                horizontalLineTo(32.9f)
                lineToRelative(-0.04f, 0.1f)
                lineToRelative(-0.06f, 0.12f)
                lineToRelative(-3.5f, 6.07f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.67f, -1.38f)
                lineToRelative(0.07f, -0.12f)
                lineToRelative(2.76f, -4.79f)
                horizontalLineToRelative(-4.3f)
                lineToRelative(-0.03f, 0.1f)
                lineToRelative(-0.07f, 0.12f)
                lineToRelative(-3.5f, 6.07f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.67f, -1.38f)
                lineToRelative(0.07f, -0.12f)
                lineToRelative(2.76f, -4.79f)
                horizontalLineToRelative(-4.3f)
                lineToRelative(-0.03f, 0.1f)
                lineToRelative(-0.07f, 0.12f)
                lineToRelative(-3.5f, 6.07f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.66f, -1.38f)
                lineToRelative(0.06f, -0.12f)
                lineToRelative(2.77f, -4.79f)
                horizontalLineToRelative(-0.6f)
                arcToRelative(7.37f, 7.37f, 0f, true, true, 0f, -14.73f)
                horizontalLineToRelative(0.16f)
                curveTo(14.07f, 11.16f, 17.66f, 7f, 24f, 7f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(8.04f, 8.04f, 0f, false, false, -7.98f, 8.2f)
                curveToRelative(0f, 0.76f, -0.65f, 1.35f, -1.4f, 1.35f)
                horizontalLineTo(13.2f)
                arcToRelative(4.7f, 4.7f, 0f, false, false, -4.7f, 4.72f)
                arcToRelative(4.7f, 4.7f, 0f, false, false, 4.7f, 4.73f)
                horizontalLineToRelative(21.6f)
                arcToRelative(4.7f, 4.7f, 0f, false, false, 4.7f, -4.73f)
                arcToRelative(4.7f, 4.7f, 0f, false, false, -4.7f, -4.72f)
                horizontalLineToRelative(-1.42f)
                curveToRelative(-0.75f, 0f, -1.4f, -0.59f, -1.4f, -1.34f)
                arcTo(8f, 8f, 0f, false, false, 24f, 9.5f)
                close()
            }
        }.build()
        return _WeatherRain48!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherRain48: ImageVector? = null
