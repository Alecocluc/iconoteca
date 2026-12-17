package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherSnowflake24: ImageVector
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
                moveTo(12f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2.55f)
                lineToRelative(1.7f, -1.7f)
                arcToRelative(1f, 1f, 0f, true, true, 1.42f, 1.4f)
                lineTo(13f, 8.39f)
                verticalLineTo(11f)
                horizontalLineToRelative(2.62f)
                lineToRelative(3.12f, -3.12f)
                arcToRelative(1f, 1f, 0f, true, true, 1.42f, 1.41f)
                lineTo(18.45f, 11f)
                horizontalLineTo(21f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-2.55f)
                lineToRelative(1.7f, 1.7f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 1.42f)
                lineTo(15.61f, 13f)
                horizontalLineTo(13f)
                verticalLineToRelative(2.62f)
                lineToRelative(3.12f, 3.12f)
                arcToRelative(1f, 1f, 0f, false, true, -1.41f, 1.42f)
                lineTo(13f, 18.45f)
                verticalLineTo(21f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-2.55f)
                lineToRelative(-1.7f, 1.7f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, -1.4f)
                lineTo(11f, 15.61f)
                verticalLineTo(13f)
                horizontalLineTo(8.38f)
                lineToRelative(-3.12f, 3.12f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, -1.41f)
                lineTo(5.55f, 13f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(2.55f)
                lineToRelative(-1.7f, -1.7f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, -1.42f)
                lineTo(8.39f, 11f)
                horizontalLineTo(11f)
                verticalLineTo(8.38f)
                lineTo(7.88f, 5.26f)
                arcToRelative(1f, 1f, 0f, false, true, 1.41f, -1.42f)
                lineTo(11f, 5.55f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _WeatherSnowflake24!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherSnowflake24: ImageVector? = null
