package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherDrizzle48: ImageVector
    get() {
        if (_WeatherDrizzle48 != null) {
            return _WeatherDrizzle48!!
        }
        _WeatherDrizzle48 = ImageVector.Builder(
            name = "WeatherDrizzle48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 6f)
                curveToRelative(6.34f, 0f, 9.93f, 4.2f, 10.45f, 9.26f)
                horizontalLineToRelative(0.16f)
                arcToRelative(7.37f, 7.37f, 0f, true, true, 0f, 14.73f)
                horizontalLineTo(32.9f)
                verticalLineTo(30f)
                horizontalLineToRelative(-0.59f)
                lineToRelative(-1.97f, 3.38f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.16f, -1.26f)
                lineToRelative(1.24f, -2.13f)
                horizontalLineToRelative(-4.26f)
                verticalLineTo(30f)
                horizontalLineToRelative(-0.85f)
                lineToRelative(-1.97f, 3.38f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.16f, -1.26f)
                lineToRelative(1.24f, -2.13f)
                horizontalLineToRelative(-4f)
                verticalLineTo(30f)
                horizontalLineToRelative(-1.1f)
                lineToRelative(-1.98f, 3.38f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.16f, -1.26f)
                lineToRelative(1.24f, -2.13f)
                horizontalLineToRelative(-0.03f)
                arcToRelative(7.37f, 7.37f, 0f, true, true, 0f, -14.73f)
                horizontalLineToRelative(0.16f)
                curveTo(14.07f, 10.16f, 17.66f, 6f, 24f, 6f)
                close()
                moveToRelative(-6.37f, 28.67f)
                curveToRelative(0.6f, 0.35f, 0.8f, 1.11f, 0.45f, 1.71f)
                lineToRelative(-1.75f, 3f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.16f, -1.26f)
                lineToRelative(1.75f, -3f)
                curveToRelative(0.35f, -0.6f, 1.11f, -0.8f, 1.71f, -0.45f)
                close()
                moveToRelative(8.45f, 1.71f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.16f, -1.26f)
                lineToRelative(-1.75f, 3f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.16f, 1.26f)
                lineToRelative(1.75f, -3f)
                close()
            }
        }.build()
        return _WeatherDrizzle48!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherDrizzle48: ImageVector? = null
