package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherSnowflake24: ImageVector
    get() {
        if (_WeatherSnowflake24 != null) {
            return _WeatherSnowflake24!!
        }
        _WeatherSnowflake24 = ImageVector.Builder(
            name = "WeatherSnowflake24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.75f, 2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(5.9f)
                lineToRelative(2.13f, -2.13f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-3.19f, 3.2f)
                verticalLineTo(11f)
                horizontalLineToRelative(2.97f)
                lineToRelative(3.2f, -3.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.07f)
                lineTo(17.6f, 11f)
                horizontalLineToRelative(3.15f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(17.6f)
                lineToRelative(2.13f, 2.13f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-3.2f, -3.19f)
                horizontalLineTo(12.5f)
                verticalLineToRelative(2.97f)
                lineToRelative(3.2f, 3.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.07f, 1.06f)
                lineTo(12.5f, 17.6f)
                verticalLineToRelative(3.15f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(17.6f)
                lineToRelative(-2.13f, 2.13f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(3.19f, -3.2f)
                verticalLineTo(12.5f)
                horizontalLineTo(8.03f)
                lineToRelative(-3.2f, 3.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.07f)
                lineTo(5.9f, 12.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineTo(5.9f)
                lineTo(3.77f, 8.87f)
                arcTo(0.75f, 0.75f, 0f, false, true, 4.83f, 7.8f)
                lineTo(8.03f, 11f)
                horizontalLineTo(11f)
                verticalLineTo(8.03f)
                lineToRelative(-3.2f, -3.2f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.07f, -1.06f)
                lineTo(11f, 5.9f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _WeatherSnowflake24!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherSnowflake24: ImageVector? = null
