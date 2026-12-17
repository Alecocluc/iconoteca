package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherCloudy20: ImageVector
    get() {
        if (_WeatherCloudy20 != null) {
            return _WeatherCloudy20!!
        }
        _WeatherCloudy20 = ImageVector.Builder(
            name = "WeatherCloudy20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 7f)
                curveToRelative(2.46f, 0f, 3.86f, 1.57f, 4.07f, 3.47f)
                horizontalLineToRelative(0.06f)
                arcTo(2.82f, 2.82f, 0f, false, true, 18f, 13.24f)
                arcTo(2.82f, 2.82f, 0f, false, true, 15.13f, 16f)
                horizontalLineTo(6.87f)
                arcTo(2.82f, 2.82f, 0f, false, true, 4f, 13.24f)
                arcToRelative(2.82f, 2.82f, 0f, false, true, 2.87f, -2.77f)
                horizontalLineToRelative(0.06f)
                curveTo(7.13f, 8.57f, 8.53f, 7f, 11f, 7f)
                close()
                moveTo(8.4f, 4f)
                curveToRelative(1.45f, 0f, 2.72f, 0.83f, 3.34f, 2.04f)
                arcTo(6.05f, 6.05f, 0f, false, false, 11f, 6f)
                curveTo(8.6f, 6f, 6.87f, 7.3f, 6.25f, 9.29f)
                lineToRelative(-0.07f, 0.21f)
                lineToRelative(-0.04f, 0.19f)
                lineToRelative(-0.17f, 0.03f)
                arcToRelative(3.73f, 3.73f, 0f, false, false, -2.71f, 2.26f)
                arcToRelative(2.62f, 2.62f, 0f, false, true, 1.2f, -4.86f)
                horizontalLineToRelative(0.22f)
                arcTo(3.77f, 3.77f, 0f, false, true, 8.39f, 4f)
                close()
            }
        }.build()
        return _WeatherCloudy20!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherCloudy20: ImageVector? = null
