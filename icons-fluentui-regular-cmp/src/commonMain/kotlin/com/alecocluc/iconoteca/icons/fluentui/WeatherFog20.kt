package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherFog20: ImageVector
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
                moveTo(6.5f, 15.02f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.09f, 1f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.09f, -0.99f)
                horizontalLineToRelative(0.09f)
                close()
                moveToRelative(-2f, -2f)
                horizontalLineToRelative(11f)
                curveToRelative(0.27f, 0f, 0.5f, 0.23f, 0.5f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.41f, 0.5f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.41f, -0.49f)
                horizontalLineToRelative(0.1f)
                close()
                moveToRelative(5.5f, -10f)
                curveToRelative(2.46f, 0f, 3.86f, 1.58f, 4.07f, 3.48f)
                horizontalLineToRelative(0.06f)
                arcTo(2.82f, 2.82f, 0f, false, true, 17f, 9.26f)
                arcToRelative(2.82f, 2.82f, 0f, false, true, -2.87f, 2.76f)
                horizontalLineTo(5.87f)
                arcTo(2.82f, 2.82f, 0f, false, true, 3f, 9.26f)
                curveTo(3f, 7.8f, 4.2f, 6.6f, 5.7f, 6.5f)
                horizontalLineToRelative(0.23f)
                curveToRelative(0.2f, -1.91f, 1.6f, -3.48f, 4.07f, -3.48f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(3.04f, 3.04f, 0f, false, false, -3.09f, 3.03f)
                curveToRelative(0f, 0.28f, -0.25f, 0.5f, -0.54f, 0.5f)
                horizontalLineToRelative(-0.55f)
                curveToRelative(-1f, 0f, -1.82f, 0.77f, -1.82f, 1.73f)
                curveToRelative(0f, 0.97f, 0.81f, 1.74f, 1.82f, 1.74f)
                horizontalLineToRelative(8.36f)
                curveToRelative(1f, 0f, 1.82f, -0.77f, 1.82f, -1.74f)
                curveToRelative(0f, -0.96f, -0.81f, -1.73f, -1.82f, -1.73f)
                horizontalLineToRelative(-0.55f)
                curveToRelative(-0.29f, 0f, -0.54f, -0.22f, -0.54f, -0.5f)
                arcTo(3.02f, 3.02f, 0f, false, false, 10f, 4.02f)
                close()
            }
        }.build()
        return _WeatherFog20!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherFog20: ImageVector? = null
