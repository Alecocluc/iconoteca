package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherHumidity24: ImageVector
    get() {
        if (_WeatherHumidity24 != null) {
            return _WeatherHumidity24!!
        }
        _WeatherHumidity24 = ImageVector.Builder(
            name = "WeatherHumidity24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.75f, 20.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(5.5f)
                close()
                moveToRelative(2.75f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-11f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(11f)
                close()
                moveToRelative(1f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(13f)
                close()
                moveTo(11.47f, 2.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                curveToRelative(0.4f, 0.4f, 2f, 2.13f, 3.5f, 4.36f)
                curveToRelative(1.25f, 1.86f, 2.5f, 4.17f, 2.86f, 6.42f)
                horizontalLineTo(5.11f)
                curveToRelative(0.36f, -2.25f, 1.61f, -4.56f, 2.86f, -6.42f)
                curveToRelative(1.5f, -2.23f, 3.1f, -3.96f, 3.5f, -4.36f)
                close()
            }
        }.build()
        return _WeatherHumidity24!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherHumidity24: ImageVector? = null
