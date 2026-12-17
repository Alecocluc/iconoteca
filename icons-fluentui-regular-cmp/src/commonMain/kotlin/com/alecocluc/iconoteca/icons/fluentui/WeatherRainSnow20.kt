package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherRainSnow20: ImageVector
    get() {
        if (_WeatherRainSnow20 != null) {
            return _WeatherRainSnow20!!
        }
        _WeatherRainSnow20 = ImageVector.Builder(
            name = "WeatherRainSnow20",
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
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.95f, 0f)
                horizontalLineTo(7.44f)
                lineToRelative(-1.5f, 2.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.9f, -0.4f)
                lineToRelative(0.03f, -0.08f)
                lineTo(6.3f, 13f)
                horizontalLineToRelative(-0.43f)
                arcTo(2.82f, 2.82f, 0f, false, true, 3f, 10.24f)
                arcToRelative(2.82f, 2.82f, 0f, false, true, 2.87f, -2.77f)
                horizontalLineToRelative(0.06f)
                curveTo(6.13f, 5.57f, 7.53f, 4f, 10f, 4f)
                close()
                moveToRelative(1.5f, 11f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(-2.2f, -0.94f)
                curveToRelative(0.22f, 0.12f, 0.31f, 0.37f, 0.24f, 0.59f)
                lineToRelative(-0.04f, 0.08f)
                lineToRelative(-0.56f, 1.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.68f, 0.2f)
                arcToRelative(0.49f, 0.49f, 0f, false, true, -0.23f, -0.59f)
                lineToRelative(0.03f, -0.08f)
                lineToRelative(0.56f, -1.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.68f, -0.2f)
                close()
                moveToRelative(4.2f, -0.06f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveTo(10f, 5f)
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
        return _WeatherRainSnow20!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherRainSnow20: ImageVector? = null
