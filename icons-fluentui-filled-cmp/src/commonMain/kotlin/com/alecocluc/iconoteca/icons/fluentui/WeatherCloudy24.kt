package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherCloudy24: ImageVector
    get() {
        if (_WeatherCloudy24 != null) {
            return _WeatherCloudy24!!
        }
        _WeatherCloudy24 = ImageVector.Builder(
            name = "WeatherCloudy24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 7f)
                curveToRelative(3.17f, 0f, 4.97f, 2.1f, 5.23f, 4.64f)
                horizontalLineToRelative(0.08f)
                arcToRelative(3.69f, 3.69f, 0f, true, true, 0f, 7.36f)
                horizontalLineTo(7.69f)
                arcToRelative(3.69f, 3.69f, 0f, true, true, 0f, -7.36f)
                horizontalLineToRelative(0.08f)
                arcTo(4.95f, 4.95f, 0f, false, true, 13f, 7f)
                close()
                moveToRelative(-3f, -3f)
                curveToRelative(1.62f, 0f, 3.05f, 0.82f, 3.9f, 2.06f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -0.9f, -0.05f)
                curveToRelative(-3f, 0f, -5.17f, 1.68f, -5.94f, 4.21f)
                lineToRelative(-0.06f, 0.24f)
                lineToRelative(-0.06f, 0.24f)
                lineToRelative(-0.2f, 0.04f)
                arcToRelative(4.68f, 4.68f, 0f, false, false, -3.46f, 3.04f)
                arcTo(3.28f, 3.28f, 0f, false, true, 5.1f, 7.9f)
                horizontalLineToRelative(0.25f)
                arcTo(4.72f, 4.72f, 0f, false, true, 10f, 4f)
                close()
            }
        }.build()
        return _WeatherCloudy24!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherCloudy24: ImageVector? = null
