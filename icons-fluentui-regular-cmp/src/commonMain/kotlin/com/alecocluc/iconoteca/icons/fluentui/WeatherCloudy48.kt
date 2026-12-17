package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherCloudy48: ImageVector
    get() {
        if (_WeatherCloudy48 != null) {
            return _WeatherCloudy48!!
        }
        _WeatherCloudy48 = ImageVector.Builder(
            name = "WeatherCloudy48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26f, 14.02f)
                curveToRelative(6.34f, 0f, 9.94f, 4.2f, 10.46f, 9.26f)
                horizontalLineToRelative(0.16f)
                arcToRelative(7.37f, 7.37f, 0f, true, true, 0f, 14.73f)
                horizontalLineTo(15.39f)
                arcToRelative(7.37f, 7.37f, 0f, false, true, -0.25f, -14.73f)
                horizontalLineToRelative(0.4f)
                curveToRelative(0.53f, -5.1f, 4.13f, -9.26f, 10.46f, -9.26f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(8.04f, 8.04f, 0f, false, false, -7.97f, 8.2f)
                curveToRelative(0f, 0.76f, -0.66f, 1.35f, -1.4f, 1.35f)
                horizontalLineTo(15.2f)
                arcToRelative(4.7f, 4.7f, 0f, false, false, -4.7f, 4.72f)
                arcToRelative(4.7f, 4.7f, 0f, false, false, 4.7f, 4.72f)
                horizontalLineToRelative(21.6f)
                arcToRelative(4.7f, 4.7f, 0f, false, false, 4.7f, -4.72f)
                arcToRelative(4.7f, 4.7f, 0f, false, false, -4.7f, -4.72f)
                horizontalLineTo(35.4f)
                curveToRelative(-0.76f, 0f, -1.41f, -0.6f, -1.41f, -1.35f)
                arcToRelative(8f, 8f, 0f, false, false, -7.98f, -8.2f)
                close()
                moveTo(20f, 8f)
                arcToRelative(9.43f, 9.43f, 0f, false, true, 7.79f, 4.1f)
                arcToRelative(15.05f, 15.05f, 0f, false, false, -3.44f, -0.01f)
                arcTo(6.65f, 6.65f, 0f, false, false, 20f, 10.46f)
                arcToRelative(6.8f, 6.8f, 0f, false, false, -6.64f, 5.7f)
                lineToRelative(-0.32f, 1.83f)
                arcToRelative(1f, 1f, 0f, false, true, -0.98f, 0.83f)
                horizontalLineTo(10.1f)
                arcToRelative(3.85f, 3.85f, 0f, false, false, -2.54f, 6.62f)
                arcToRelative(9.27f, 9.27f, 0f, false, false, -1.05f, 2.1f)
                arcToRelative(6.55f, 6.55f, 0f, false, true, 4.04f, -11.75f)
                horizontalLineToRelative(0.15f)
                arcTo(9.44f, 9.44f, 0f, false, true, 20f, 8f)
                close()
            }
        }.build()
        return _WeatherCloudy48!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherCloudy48: ImageVector? = null
