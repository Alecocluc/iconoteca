package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherDrizzle20: ImageVector
    get() {
        if (_WeatherDrizzle20 != null) {
            return _WeatherDrizzle20!!
        }
        _WeatherDrizzle20 = ImageVector.Builder(
            name = "WeatherDrizzle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 3f)
                curveToRelative(2.46f, 0f, 3.86f, 1.57f, 4.07f, 3.47f)
                horizontalLineToRelative(0.06f)
                arcTo(2.82f, 2.82f, 0f, false, true, 17f, 9.24f)
                arcTo(2.82f, 2.82f, 0f, false, true, 14.13f, 12f)
                horizontalLineToRelative(-0.73f)
                lineToRelative(-0.96f, 1.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.88f, -0.48f)
                lineToRelative(0.7f, -1.26f)
                horizontalLineTo(10.4f)
                lineToRelative(-0.96f, 1.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.88f, -0.48f)
                lineToRelative(0.7f, -1.26f)
                horizontalLineTo(7.4f)
                lineToRelative(-0.96f, 1.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.88f, -0.48f)
                lineToRelative(0.7f, -1.26f)
                horizontalLineToRelative(-0.39f)
                arcTo(2.82f, 2.82f, 0f, false, true, 3f, 9.24f)
                curveToRelative(0f, -1.47f, 1.2f, -2.67f, 2.7f, -2.76f)
                horizontalLineToRelative(0.23f)
                curveTo(6.13f, 4.55f, 7.53f, 3f, 10f, 3f)
                close()
                moveToRelative(-2.89f, 8f)
                horizontalLineToRelative(7.07f)
                curveToRelative(1f, 0f, 1.82f, -0.78f, 1.82f, -1.74f)
                reflectiveCurveToRelative(-0.81f, -1.74f, -1.82f, -1.74f)
                horizontalLineToRelative(-0.55f)
                curveToRelative(-0.29f, 0f, -0.54f, -0.22f, -0.54f, -0.5f)
                arcTo(3.02f, 3.02f, 0f, false, false, 10f, 4f)
                arcToRelative(3.04f, 3.04f, 0f, false, false, -3.09f, 3.02f)
                curveToRelative(0f, 0.28f, -0.25f, 0.5f, -0.54f, 0.5f)
                horizontalLineToRelative(-0.55f)
                curveToRelative(-1f, 0f, -1.82f, 0.78f, -1.82f, 1.74f)
                reflectiveCurveTo(4.81f, 11f, 5.82f, 11f)
                horizontalLineTo(7.1f)
                close()
                moveToRelative(0.64f, 3.32f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.18f, 0.68f)
                lineToRelative(-1f, 1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.86f, -0.5f)
                lineToRelative(1f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.68f, -0.18f)
                close()
                moveToRelative(3.18f, 0.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.86f, -0.5f)
                lineToRelative(-1f, 1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.86f, 0.5f)
                lineToRelative(1f, -1.75f)
                close()
            }
        }.build()
        return _WeatherDrizzle20!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherDrizzle20: ImageVector? = null
