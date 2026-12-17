package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherHumidity20: ImageVector
    get() {
        if (_WeatherHumidity20 != null) {
            return _WeatherHumidity20!!
        }
        _WeatherHumidity20 = ImageVector.Builder(
            name = "WeatherHumidity20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(2.1f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(5.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(8.2f)
                close()
                moveToRelative(0.75f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-9.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(9.7f)
                close()
                moveToRelative(0.15f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(10f)
                close()
                moveTo(9.65f, 2.15f)
                curveToRelative(0.2f, -0.2f, 0.51f, -0.2f, 0.7f, 0f)
                curveToRelative(0.54f, 0.53f, 1.81f, 2.06f, 2.95f, 3.9f)
                arcTo(17f, 17f, 0f, false, true, 15.18f, 10f)
                horizontalLineToRelative(-1.05f)
                arcToRelative(16.75f, 16.75f, 0f, false, false, -1.68f, -3.42f)
                arcTo(26.84f, 26.84f, 0f, false, false, 10f, 3.24f)
                curveToRelative(-0.59f, 0.67f, -1.56f, 1.9f, -2.45f, 3.34f)
                curveToRelative(-0.69f, 1.1f, -1.3f, 2.3f, -1.67f, 3.42f)
                horizontalLineTo(4.83f)
                arcTo(17f, 17f, 0f, false, true, 6.7f, 6.05f)
                arcToRelative(25.3f, 25.3f, 0f, false, true, 2.95f, -3.9f)
                close()
            }
        }.build()
        return _WeatherHumidity20!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherHumidity20: ImageVector? = null
