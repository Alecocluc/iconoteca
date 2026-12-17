package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WeatherMoonOff24: ImageVector
    get() {
        if (_WeatherMoonOff24 != null) {
            return _WeatherMoonOff24!!
        }
        _WeatherMoonOff24 = ImageVector.Builder(
            name = "WeatherMoonOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(8.2f, 8.2f)
                curveToRelative(-1.18f, 2.19f, -3.2f, 3.73f, -6.93f, 5.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.36f, 1.13f)
                arcToRelative(10f, 10f, 0f, false, false, 15.1f, 1.6f)
                lineToRelative(2.49f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(13.09f, 1.12f)
                arcToRelative(10f, 10f, 0f, false, true, 3.71f, 13.56f)
                lineTo(11.5f, 8.31f)
                curveToRelative(0.25f, -1.56f, 0.15f, -3.3f, -0.35f, -5.37f)
                arcTo(0.75f, 0.75f, 0f, false, true, 11.9f, 2f)
                curveToRelative(1.55f, 0.09f, 3.08f, 0.53f, 4.46f, 1.33f)
                close()
            }
        }.build()
        return _WeatherMoonOff24!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherMoonOff24: ImageVector? = null
