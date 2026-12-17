package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherFog48: ImageVector
    get() {
        if (_WeatherFog48 != null) {
            return _WeatherFog48!!
        }
        _WeatherFog48 = ImageVector.Builder(
            name = "WeatherFog48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.25f, 38f)
                horizontalLineToRelative(17.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0.13f, 2.49f)
                horizontalLineTo(15.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -0.13f, -2.48f)
                lineToRelative(0.13f, -0.01f)
                close()
                moveToRelative(-6f, -5f)
                horizontalLineToRelative(29.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0.13f, 2.49f)
                horizontalLineTo(9.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -0.13f, -2.48f)
                lineToRelative(0.13f, -0.01f)
                close()
                moveTo(24f, 7f)
                curveToRelative(6.34f, 0f, 9.93f, 4.2f, 10.45f, 9.26f)
                horizontalLineToRelative(0.16f)
                arcToRelative(7.37f, 7.37f, 0f, true, true, 0f, 14.73f)
                horizontalLineTo(13.38f)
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
        return _WeatherFog48!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherFog48: ImageVector? = null
