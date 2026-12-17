package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherRain48: ImageVector
    get() {
        if (_WeatherRain48 != null) {
            return _WeatherRain48!!
        }
        _WeatherRain48 = ImageVector.Builder(
            name = "WeatherRain48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 7f)
                curveToRelative(6.34f, 0f, 9.93f, 4.2f, 10.45f, 9.26f)
                horizontalLineToRelative(0.16f)
                arcToRelative(7.37f, 7.37f, 0f, true, true, 0f, 14.73f)
                horizontalLineToRelative(-0.06f)
                lineToRelative(-4.3f, 7.16f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -3.08f, -1.66f)
                lineToRelative(0.08f, -0.14f)
                lineToRelative(3.21f, -5.36f)
                horizontalLineToRelative(-3.91f)
                lineToRelative(-4.3f, 7.16f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -3.08f, -1.66f)
                lineToRelative(0.08f, -0.14f)
                lineToRelative(3.21f, -5.36f)
                horizontalLineToRelative(-3.91f)
                lineToRelative(-4.3f, 7.16f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -3.08f, -1.66f)
                lineToRelative(0.08f, -0.14f)
                lineToRelative(3.21f, -5.36f)
                horizontalLineToRelative(-1.08f)
                arcToRelative(7.37f, 7.37f, 0f, true, true, 0f, -14.73f)
                horizontalLineToRelative(0.16f)
                curveTo(14.07f, 11.16f, 17.66f, 7f, 24f, 7f)
                close()
            }
        }.build()
        return _WeatherRain48!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherRain48: ImageVector? = null
