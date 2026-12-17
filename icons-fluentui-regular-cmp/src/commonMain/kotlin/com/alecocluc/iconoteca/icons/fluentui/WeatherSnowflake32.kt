package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherSnowflake32: ImageVector
    get() {
        if (_WeatherSnowflake32 != null) {
            return _WeatherSnowflake32!!
        }
        _WeatherSnowflake32 = ImageVector.Builder(
            name = "WeatherSnowflake32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(5.09f)
                lineToRelative(3.3f, -3.3f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, 1.42f)
                lineTo(17f, 10.9f)
                verticalLineTo(15f)
                horizontalLineToRelative(4.09f)
                lineToRelative(4.7f, -4.7f)
                arcToRelative(1f, 1f, 0f, true, true, 1.42f, 1.4f)
                lineTo(23.9f, 15f)
                horizontalLineTo(29f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-5.09f)
                lineToRelative(3.3f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.4f)
                lineTo(21.1f, 17f)
                horizontalLineTo(17f)
                verticalLineToRelative(4.09f)
                lineToRelative(4.7f, 4.7f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 1.42f)
                lineTo(17f, 23.9f)
                verticalLineTo(29f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-5.09f)
                lineToRelative(-3.3f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.42f)
                lineToRelative(4.7f, -4.7f)
                verticalLineTo(17f)
                horizontalLineToRelative(-4.09f)
                lineToRelative(-4.7f, 4.7f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, -1.4f)
                lineTo(8.1f, 17f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(5.09f)
                lineToRelative(-3.3f, -3.3f)
                arcToRelative(1f, 1f, 0f, true, true, 1.42f, -1.4f)
                lineToRelative(4.7f, 4.7f)
                horizontalLineTo(15f)
                verticalLineToRelative(-4.09f)
                lineToRelative(-4.7f, -4.7f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, -1.42f)
                lineTo(15f, 8.1f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _WeatherSnowflake32!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherSnowflake32: ImageVector? = null
