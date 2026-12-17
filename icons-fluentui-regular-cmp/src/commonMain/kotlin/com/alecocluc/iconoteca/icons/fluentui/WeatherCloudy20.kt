package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherCloudy20: ImageVector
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
                moveToRelative(0f, 1f)
                arcToRelative(3.04f, 3.04f, 0f, false, false, -3.09f, 3.02f)
                curveToRelative(0f, 0.28f, -0.25f, 0.5f, -0.54f, 0.5f)
                horizontalLineToRelative(-0.55f)
                curveToRelative(-1f, 0f, -1.82f, 0.78f, -1.82f, 1.74f)
                reflectiveCurveTo(5.81f, 15f, 6.82f, 15f)
                horizontalLineToRelative(8.36f)
                curveToRelative(1f, 0f, 1.82f, -0.78f, 1.82f, -1.74f)
                reflectiveCurveToRelative(-0.81f, -1.74f, -1.82f, -1.74f)
                horizontalLineToRelative(-0.55f)
                curveToRelative(-0.29f, 0f, -0.54f, -0.22f, -0.54f, -0.5f)
                arcTo(3.02f, 3.02f, 0f, false, false, 11f, 8f)
                close()
                moveTo(8.4f, 4f)
                curveToRelative(1.45f, 0f, 2.72f, 0.83f, 3.34f, 2.04f)
                arcToRelative(6.05f, 6.05f, 0f, false, false, -1.28f, -0.02f)
                arcToRelative(2.65f, 2.65f, 0f, false, false, -4.7f, 1.2f)
                lineToRelative(-0.04f, 0.22f)
                arcToRelative(1f, 1f, 0f, false, true, -0.99f, 0.82f)
                horizontalLineToRelative(-0.26f)
                curveToRelative(-0.81f, 0f, -1.47f, 0.67f, -1.47f, 1.5f)
                curveToRelative(0f, 0.57f, 0.31f, 1.06f, 0.78f, 1.31f)
                curveToRelative(-0.22f, 0.28f, -0.4f, 0.58f, -0.52f, 0.9f)
                arcToRelative(2.62f, 2.62f, 0f, false, true, 1.2f, -4.85f)
                horizontalLineToRelative(0.22f)
                arcTo(3.77f, 3.77f, 0f, false, true, 8.39f, 4f)
                close()
            }
        }.build()
        return _WeatherCloudy20!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherCloudy20: ImageVector? = null
