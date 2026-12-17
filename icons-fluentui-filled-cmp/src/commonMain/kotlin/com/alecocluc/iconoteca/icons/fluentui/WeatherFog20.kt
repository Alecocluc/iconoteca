package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherFog20: ImageVector
    get() {
        if (_WeatherFog20 != null) {
            return _WeatherFog20!!
        }
        _WeatherFog20 = ImageVector.Builder(
            name = "WeatherFog20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 15f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.09f, 1f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.09f, -1f)
                horizontalLineToRelative(0.09f)
                close()
                moveToRelative(-2f, -2f)
                horizontalLineToRelative(11f)
                curveToRelative(0.27f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.41f, 0.5f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.41f, -0.5f)
                horizontalLineToRelative(0.1f)
                close()
                moveTo(10f, 3f)
                curveToRelative(2.46f, 0f, 3.86f, 1.57f, 4.07f, 3.47f)
                horizontalLineToRelative(0.06f)
                arcTo(2.82f, 2.82f, 0f, false, true, 17f, 9.24f)
                arcTo(2.82f, 2.82f, 0f, false, true, 14.13f, 12f)
                horizontalLineTo(5.87f)
                arcTo(2.82f, 2.82f, 0f, false, true, 3f, 9.24f)
                curveToRelative(0f, -1.47f, 1.2f, -2.67f, 2.7f, -2.76f)
                horizontalLineToRelative(0.23f)
                curveTo(6.13f, 4.55f, 7.53f, 3f, 10f, 3f)
                close()
            }
        }.build()
        return _WeatherFog20!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherFog20: ImageVector? = null
