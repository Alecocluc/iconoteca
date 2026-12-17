package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherSnowflake20: ImageVector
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
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(3.04f)
                lineToRelative(1.9f, -1.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.71f)
                lineToRelative(-2.6f, 2.6f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(2.54f)
                lineToRelative(2.6f, -2.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.71f, 0.7f)
                lineToRelative(-1.9f, 1.9f)
                horizontalLineToRelative(3.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3.04f)
                lineToRelative(1.9f, 1.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, 0.7f)
                lineToRelative(-2.6f, -2.6f)
                horizontalLineTo(10.5f)
                verticalLineToRelative(2.54f)
                lineToRelative(2.6f, 2.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.71f)
                lineToRelative(-1.9f, -1.9f)
                verticalLineToRelative(3.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-3.04f)
                lineToRelative(-1.9f, 1.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.71f)
                lineToRelative(2.6f, -2.6f)
                verticalLineTo(10.5f)
                horizontalLineTo(6.96f)
                lineToRelative(-2.6f, 2.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, -0.7f)
                lineToRelative(1.9f, -1.9f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(3.04f)
                lineToRelative(-1.9f, -1.9f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.71f, -0.7f)
                lineToRelative(2.6f, 2.6f)
                horizontalLineTo(9.5f)
                verticalLineTo(6.96f)
                lineToRelative(-2.6f, -2.6f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.71f)
                lineToRelative(1.9f, 1.9f)
                verticalLineTo(2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _WeatherSnowflake20!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherSnowflake20: ImageVector? = null
