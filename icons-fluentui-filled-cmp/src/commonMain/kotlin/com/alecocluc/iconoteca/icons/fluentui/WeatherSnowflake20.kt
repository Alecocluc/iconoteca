package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherSnowflake20: ImageVector
    get() {
        if (_WeatherSnowflake20 != null) {
            return _WeatherSnowflake20!!
        }
        _WeatherSnowflake20 = ImageVector.Builder(
            name = "WeatherSnowflake20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.19f)
                lineToRelative(1.47f, -1.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-2.53f, 2.53f)
                verticalLineToRelative(2.19f)
                horizontalLineToRelative(2.19f)
                lineToRelative(2.53f, -2.53f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-1.47f, 1.47f)
                horizontalLineToRelative(2.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.19f)
                lineToRelative(1.47f, 1.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-2.53f, -2.53f)
                horizontalLineToRelative(-2.19f)
                verticalLineToRelative(2.19f)
                lineToRelative(2.53f, 2.53f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-1.47f, -1.47f)
                verticalLineToRelative(2.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-2.19f)
                lineToRelative(-1.47f, 1.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(2.53f, -2.53f)
                verticalLineToRelative(-2.19f)
                horizontalLineTo(7.06f)
                lineToRelative(-2.53f, 2.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(1.47f, -1.47f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(2.19f)
                lineTo(3.47f, 7.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(2.53f, 2.53f)
                horizontalLineToRelative(2.19f)
                verticalLineTo(7.06f)
                lineTo(6.72f, 4.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(1.47f, 1.47f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _WeatherSnowflake20!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherSnowflake20: ImageVector? = null
