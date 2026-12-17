package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherFog48: ImageVector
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
                moveTo(32.25f, 38.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0.14f, 3.5f)
                horizontalLineTo(15.75f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -0.14f, -3.5f)
                horizontalLineToRelative(16.64f)
                close()
                moveToRelative(6f, -6f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0.14f, 3.5f)
                horizontalLineTo(9.75f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -0.14f, -3.49f)
                horizontalLineToRelative(28.64f)
                close()
                moveTo(24f, 6.01f)
                curveToRelative(6.34f, 0f, 9.93f, 4.2f, 10.45f, 9.26f)
                horizontalLineToRelative(0.16f)
                arcToRelative(7.37f, 7.37f, 0f, true, true, 0f, 14.73f)
                horizontalLineTo(13.38f)
                arcToRelative(7.37f, 7.37f, 0f, true, true, 0f, -14.73f)
                horizontalLineToRelative(0.16f)
                curveToRelative(0.53f, -5.1f, 4.12f, -9.26f, 10.46f, -9.26f)
                close()
            }
        }.build()
        return _WeatherFog48!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherFog48: ImageVector? = null
