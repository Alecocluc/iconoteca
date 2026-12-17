package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherRainSnow48: ImageVector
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
                moveTo(24f, 7f)
                curveToRelative(6.34f, 0f, 9.93f, 4.2f, 10.46f, 9.26f)
                horizontalLineToRelative(0.16f)
                arcToRelative(7.37f, 7.37f, 0f, true, true, 0f, 14.73f)
                horizontalLineToRelative(-2.7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 30.5f, 33f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.41f, -2.01f)
                horizontalLineTo(18.56f)
                lineToRelative(-4.31f, 7.17f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -3.08f, -1.66f)
                lineToRelative(0.08f, -0.14f)
                lineToRelative(3.22f, -5.37f)
                horizontalLineTo(13.4f)
                arcToRelative(7.37f, 7.37f, 0f, true, true, 0f, -14.73f)
                horizontalLineToRelative(0.16f)
                curveTo(14.07f, 11.16f, 17.67f, 7f, 24f, 7f)
                close()
                moveToRelative(-0.41f, 27.27f)
                curveToRelative(0.77f, 0.48f, 1.04f, 1.47f, 0.64f, 2.27f)
                lineToRelative(-0.07f, 0.14f)
                lineToRelative(-0.92f, 1.49f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -3.06f, -1.7f)
                lineToRelative(0.08f, -0.14f)
                lineToRelative(0.92f, -1.49f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 2.4f, -0.57f)
                close()
                moveToRelative(4.91f, 0.73f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveToRelative(5f, -1f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
            }
        }.build()
        return _WeatherRainSnow48!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherRainSnow48: ImageVector? = null
