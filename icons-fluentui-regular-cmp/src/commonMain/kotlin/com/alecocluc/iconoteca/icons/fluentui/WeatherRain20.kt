package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherRain20: ImageVector
    get() {
        if (_WeatherRain20 != null) {
            return _WeatherRain20!!
        }
        _WeatherRain20 = ImageVector.Builder(
            name = "WeatherRain20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 4f)
                curveToRelative(2.46f, 0f, 3.86f, 1.57f, 4.07f, 3.47f)
                horizontalLineToRelative(0.06f)
                arcTo(2.82f, 2.82f, 0f, false, true, 17f, 10.24f)
                arcTo(2.82f, 2.82f, 0f, false, true, 14.13f, 13f)
                horizontalLineToRelative(-0.7f)
                lineToRelative(-0.02f, 0.03f)
                lineToRelative(-1.48f, 2.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.91f, -0.39f)
                lineToRelative(0.03f, -0.08f)
                lineTo(12.3f, 13f)
                horizontalLineToRelative(-1.85f)
                lineToRelative(-0.02f, 0.03f)
                lineToRelative(-1.48f, 2.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.91f, -0.39f)
                lineToRelative(0.03f, -0.08f)
                lineTo(9.3f, 13f)
                horizontalLineTo(7.43f)
                lineToRelative(-1.49f, 2.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, 0.23f)
                lineToRelative(-0.08f, -0.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.23f, -0.6f)
                lineToRelative(0.03f, -0.08f)
                lineTo(6.3f, 13f)
                horizontalLineToRelative(-0.42f)
                arcTo(2.82f, 2.82f, 0f, false, true, 3f, 10.24f)
                curveToRelative(0f, -1.47f, 1.2f, -2.67f, 2.7f, -2.76f)
                horizontalLineToRelative(0.23f)
                curveTo(6.13f, 5.55f, 7.53f, 4f, 10f, 4f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(3.04f, 3.04f, 0f, false, false, -3.09f, 3.02f)
                curveToRelative(0f, 0.28f, -0.25f, 0.5f, -0.54f, 0.5f)
                horizontalLineToRelative(-0.55f)
                curveToRelative(-1f, 0f, -1.82f, 0.78f, -1.82f, 1.74f)
                reflectiveCurveTo(4.81f, 12f, 5.82f, 12f)
                horizontalLineToRelative(8.36f)
                curveToRelative(1f, 0f, 1.82f, -0.78f, 1.82f, -1.74f)
                reflectiveCurveToRelative(-0.81f, -1.74f, -1.82f, -1.74f)
                horizontalLineToRelative(-0.55f)
                curveToRelative(-0.29f, 0f, -0.54f, -0.22f, -0.54f, -0.5f)
                arcTo(3.02f, 3.02f, 0f, false, false, 10f, 5f)
                close()
            }
        }.build()
        return _WeatherRain20!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherRain20: ImageVector? = null
