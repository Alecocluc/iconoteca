package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherRainSnow48: ImageVector
    get() {
        if (_WeatherRainSnow48 != null) {
            return _WeatherRainSnow48!!
        }
        _WeatherRainSnow48 = ImageVector.Builder(
            name = "WeatherRainSnow48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(29.07f, 35.12f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveTo(24f, 7f)
                curveToRelative(6.34f, 0f, 9.93f, 4.2f, 10.46f, 9.26f)
                horizontalLineToRelative(0.16f)
                arcToRelative(7.37f, 7.37f, 0f, true, true, 0f, 14.73f)
                horizontalLineToRelative(-2.67f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.38f, 2.07f)
                arcTo(1.5f, 1.5f, 0f, false, true, 29.18f, 31f)
                horizontalLineTo(17.42f)
                lineToRelative(-0.04f, 0.1f)
                lineToRelative(-0.06f, 0.12f)
                lineToRelative(-3.5f, 6.07f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.67f, -1.38f)
                lineToRelative(0.07f, -0.12f)
                lineToRelative(2.76f, -4.79f)
                horizontalLineToRelative(-0.6f)
                arcToRelative(7.37f, 7.37f, 0f, true, true, 0f, -14.73f)
                horizontalLineToRelative(0.17f)
                curveTo(14.07f, 11.16f, 17.66f, 7f, 24f, 7f)
                close()
                moveToRelative(-0.65f, 26.32f)
                curveToRelative(0.68f, 0.39f, 0.94f, 1.22f, 0.62f, 1.92f)
                lineToRelative(-0.07f, 0.13f)
                lineToRelative(-1.08f, 1.89f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.66f, -1.38f)
                lineToRelative(0.06f, -0.12f)
                lineToRelative(1.09f, -1.9f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.04f, -0.54f)
                close()
                moveToRelative(10.72f, 0.3f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveTo(24f, 9.5f)
                arcToRelative(8.04f, 8.04f, 0f, false, false, -7.97f, 8.2f)
                curveToRelative(0f, 0.76f, -0.66f, 1.35f, -1.41f, 1.35f)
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
        return _WeatherRainSnow48!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherRainSnow48: ImageVector? = null
