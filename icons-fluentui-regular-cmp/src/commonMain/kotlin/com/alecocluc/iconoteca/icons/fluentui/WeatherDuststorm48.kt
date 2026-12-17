package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherDuststorm48: ImageVector
    get() {
        if (_WeatherDuststorm48 != null) {
            return _WeatherDuststorm48!!
        }
        _WeatherDuststorm48 = ImageVector.Builder(
            name = "WeatherDuststorm48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 11f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, -7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, 7f)
                close()
                moveTo(23f, 7f)
                curveToRelative(-4.3f, 0f, -7.83f, 3.4f, -8f, 7.7f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0.1f)
                arcToRelative(5.51f, 5.51f, 0f, true, true, 5.5f, 5.7f)
                horizontalLineTo(5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineTo(23f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, -16f)
                close()
                moveToRelative(14.99f, 11.5f)
                arcToRelative(6.03f, 6.03f, 0f, false, false, -5.86f, 4.56f)
                lineToRelative(-0.1f, 0.39f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.43f, 0.6f)
                lineToRelative(0.1f, -0.38f)
                arcTo(3.53f, 3.53f, 0f, false, true, 37.99f, 21f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0.01f, 7f)
                horizontalLineTo(5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineTo(30f)
                curveToRelative(1.64f, 0f, 3f, 1.37f, 3f, 3.04f)
                arcToRelative(2.92f, 2.92f, 0f, false, true, -5.54f, 1.35f)
                lineToRelative(-0.1f, -0.2f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.23f, 1.12f)
                lineToRelative(0.1f, 0.2f)
                arcToRelative(5.42f, 5.42f, 0f, false, false, 10.27f, -2.47f)
                curveToRelative(0f, -1.12f, -0.33f, -2.16f, -0.9f, -3.04f)
                horizontalLineTo(38f)
                arcToRelative(6f, 6f, 0f, true, false, -0.01f, -12f)
                close()
                moveTo(19f, 39f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveToRelative(2.5f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
                moveTo(40f, 12f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveToRelative(2.5f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
            }
        }.build()
        return _WeatherDuststorm48!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherDuststorm48: ImageVector? = null
