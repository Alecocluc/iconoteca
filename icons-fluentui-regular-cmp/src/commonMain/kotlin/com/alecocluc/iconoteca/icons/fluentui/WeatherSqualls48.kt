package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherSqualls48: ImageVector
    get() {
        if (_WeatherSqualls48 != null) {
            return _WeatherSqualls48!!
        }
        _WeatherSqualls48 = ImageVector.Builder(
            name = "WeatherSqualls48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 15.7f)
                arcToRelative(8.01f, 8.01f, 0f, true, true, 8f, 8.3f)
                horizontalLineTo(5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineTo(23f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -5.5f, -5.7f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.5f, -0.1f)
                close()
                moveToRelative(17.13f, 8.36f)
                arcTo(6.03f, 6.03f, 0f, false, true, 44f, 25.5f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineToRelative(-3.4f)
                arcToRelative(5.45f, 5.45f, 0f, false, true, -4.51f, 8.5f)
                arcToRelative(5.42f, 5.42f, 0f, false, true, -4.86f, -3f)
                lineToRelative(-0.1f, -0.2f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.24f, -1.1f)
                lineToRelative(0.1f, 0.18f)
                arcTo(2.92f, 2.92f, 0f, false, false, 33f, 34.54f)
                arcToRelative(3.03f, 3.03f, 0f, false, false, -3f, -3.04f)
                horizontalLineTo(5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineTo(38f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -0.01f, -7f)
                arcToRelative(3.53f, 3.53f, 0f, false, false, -3.43f, 2.67f)
                lineToRelative(-0.1f, 0.38f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.42f, -0.6f)
                lineToRelative(0.1f, -0.39f)
                close()
            }
        }.build()
        return _WeatherSqualls48!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherSqualls48: ImageVector? = null
