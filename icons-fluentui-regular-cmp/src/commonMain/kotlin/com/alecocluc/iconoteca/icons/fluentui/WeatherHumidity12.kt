package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WeatherHumidity12: ImageVector
    get() {
        if (_WeatherHumidity12 != null) {
            return _WeatherHumidity12!!
        }
        _WeatherHumidity12 = ImageVector.Builder(
            name = "WeatherHumidity12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(1.25f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(5.5f)
                close()
                moveTo(9f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(6f)
                close()
                moveTo(6f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.35f, 0.15f)
                curveToRelative(0.26f, 0.25f, 1.04f, 1.03f, 1.75f, 2.07f)
                curveToRelative(0.36f, 0.52f, 0.71f, 1.13f, 0.98f, 1.78f)
                horizontalLineToRelative(-1.1f)
                curveToRelative(-0.2f, -0.42f, -0.44f, -0.83f, -0.7f, -1.22f)
                curveToRelative(-0.46f, -0.66f, -0.94f, -1.2f, -1.28f, -1.56f)
                curveToRelative(-0.34f, 0.35f, -0.82f, 0.9f, -1.28f, 1.56f)
                curveToRelative(-0.26f, 0.39f, -0.5f, 0.8f, -0.7f, 1.22f)
                horizontalLineToRelative(-1.1f)
                curveToRelative(0.27f, -0.65f, 0.62f, -1.26f, 0.98f, -1.78f)
                curveToRelative(0.71f, -1.04f, 1.49f, -1.82f, 1.74f, -2.07f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6f, 1f)
                close()
            }
        }.build()
        return _WeatherHumidity12!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherHumidity12: ImageVector? = null
