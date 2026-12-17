package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherSnowflake48: ImageVector
    get() {
        if (_WeatherSnowflake48 != null) {
            return _WeatherSnowflake48!!
        }
        _WeatherSnowflake48 = ImageVector.Builder(
            name = "WeatherSnowflake48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24.25f, 3.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(8.73f)
                lineToRelative(5.12f, -5.11f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 1.76f)
                lineToRelative(-6.88f, 6.89f)
                verticalLineTo(23f)
                horizontalLineToRelative(5.98f)
                lineToRelative(6.89f, -6.88f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 1.76f)
                lineTo(35.02f, 23f)
                horizontalLineToRelative(8.73f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-8.73f)
                lineToRelative(4.86f, 4.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, 1.76f)
                lineToRelative(-6.64f, -6.63f)
                horizontalLineTo(25.5f)
                verticalLineToRelative(5.98f)
                lineToRelative(6.63f, 6.64f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, 1.76f)
                lineToRelative(-4.87f, -4.86f)
                verticalLineToRelative(8.73f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-8.73f)
                lineToRelative(-5.12f, 5.11f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.76f)
                lineTo(23f, 31.48f)
                verticalLineTo(25.5f)
                horizontalLineToRelative(-5.98f)
                lineToRelative(-6.89f, 6.88f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.76f)
                lineToRelative(5.11f, -5.12f)
                horizontalLineTo(4.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(8.73f)
                lineToRelative(-5.36f, -5.37f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, -1.76f)
                lineTo(17.02f, 23f)
                horizontalLineTo(23f)
                verticalLineToRelative(-5.98f)
                lineToRelative(-7.13f, -7.14f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, -1.76f)
                lineTo(23f, 13.48f)
                verticalLineTo(4.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                close()
            }
        }.build()
        return _WeatherSnowflake48!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherSnowflake48: ImageVector? = null
