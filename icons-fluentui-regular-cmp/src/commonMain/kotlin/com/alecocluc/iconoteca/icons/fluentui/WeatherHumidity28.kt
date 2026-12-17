package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherHumidity28: ImageVector
    get() {
        if (_WeatherHumidity28 != null) {
            return _WeatherHumidity28!!
        }
        _WeatherHumidity28 = ImageVector.Builder(
            name = "WeatherHumidity28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.25f, 24.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(6.5f)
                close()
                moveToRelative(3f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(12.5f)
                close()
                moveToRelative(1.25f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-15f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(15f)
                close()
                moveToRelative(0.25f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(15.5f)
                close()
                moveTo(13.47f, 2.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                curveToRelative(0.52f, 0.52f, 2.5f, 2.61f, 4.34f, 5.32f)
                curveToRelative(1.3f, 1.9f, 2.58f, 4.17f, 3.22f, 6.46f)
                horizontalLineToRelative(-1.56f)
                arcToRelative(22.3f, 22.3f, 0f, false, false, -2.9f, -5.62f)
                arcTo(41.03f, 41.03f, 0f, false, false, 14f, 3.84f)
                curveToRelative(-0.8f, 0.87f, -2.26f, 2.53f, -3.63f, 4.54f)
                arcTo(22.3f, 22.3f, 0f, false, false, 7.47f, 14f)
                horizontalLineTo(5.91f)
                arcToRelative(22.87f, 22.87f, 0f, false, true, 3.22f, -6.46f)
                curveToRelative(1.85f, -2.7f, 3.82f, -4.8f, 4.34f, -5.32f)
                close()
            }
        }.build()
        return _WeatherHumidity28!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherHumidity28: ImageVector? = null
