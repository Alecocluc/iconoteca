package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherHumidity48: ImageVector
    get() {
        if (_WeatherHumidity48 != null) {
            return _WeatherHumidity48!!
        }
        _WeatherHumidity48 = ImageVector.Builder(
            name = "WeatherHumidity48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(29.25f, 41.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-10.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(10.5f)
                close()
                moveToRelative(5.5f, -5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-21.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(21.5f)
                close()
                moveToRelative(2f, -5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-25.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(25.5f)
                close()
                moveToRelative(0.5f, -5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-26.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(26.5f)
                close()
                moveTo(24f, 4f)
                curveToRelative(0.33f, 0f, 0.65f, 0.13f, 0.88f, 0.37f)
                curveToRelative(0.87f, 0.86f, 4.25f, 4.12f, 7.41f, 8.46f)
                curveToRelative(2.42f, 3.32f, 4.81f, 7.42f, 5.77f, 11.67f)
                horizontalLineTo(35.5f)
                curveToRelative(-0.92f, -3.54f, -2.96f, -7.1f, -5.22f, -10.2f)
                arcTo(64.04f, 64.04f, 0f, false, false, 24f, 7f)
                arcToRelative(63.68f, 63.68f, 0f, false, false, -6.36f, 7.38f)
                curveToRelative(-2.23f, 3.07f, -4.24f, 6.59f, -5.14f, 10.11f)
                horizontalLineTo(9.93f)
                curveToRelative(0.94f, -4.23f, 3.29f, -8.28f, 5.68f, -11.58f)
                curveToRelative(3.13f, -4.3f, 6.52f, -7.56f, 7.5f, -8.55f)
                curveToRelative(0.24f, -0.24f, 0.56f, -0.37f, 0.9f, -0.37f)
                close()
            }
        }.build()
        return _WeatherHumidity48!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherHumidity48: ImageVector? = null
