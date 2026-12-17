package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TemperatureDegreeCelsius48: ImageVector
    get() {
        if (_TemperatureDegreeCelsius48 != null) {
            return _TemperatureDegreeCelsius48!!
        }
        _TemperatureDegreeCelsius48 = ImageVector.Builder(
            name = "TemperatureDegreeCelsius48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 14.5f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(4f, -6.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 0f, 13f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 0f, -13f)
                close()
                moveToRelative(14.13f, 5.7f)
                curveTo(22.76f, 15.85f, 21.5f, 19.2f, 21.5f, 24f)
                curveToRelative(0f, 4.79f, 1.26f, 8.15f, 3.13f, 10.3f)
                arcTo(9.47f, 9.47f, 0f, false, false, 32f, 37.5f)
                curveToRelative(2.93f, 0f, 5.5f, -1.06f, 7.37f, -3.2f)
                arcToRelative(11.3f, 11.3f, 0f, false, false, 2f, -3.41f)
                curveToRelative(0.2f, -0.52f, 0.7f, -0.89f, 1.25f, -0.89f)
                curveToRelative(0.84f, 0f, 1.45f, 0.8f, 1.16f, 1.58f)
                arcToRelative(13.87f, 13.87f, 0f, false, true, -2.53f, 4.37f)
                arcTo(11.97f, 11.97f, 0f, false, true, 32f, 40f)
                curveToRelative(-3.56f, 0f, -6.86f, -1.31f, -9.25f, -4.05f)
                curveTo(20.37f, 33.22f, 19f, 29.2f, 19f, 24f)
                curveToRelative(0f, -5.21f, 1.37f, -9.22f, 3.75f, -11.95f)
                arcTo(11.97f, 11.97f, 0f, false, true, 32f, 8f)
                curveToRelative(3.56f, 0f, 6.86f, 1.31f, 9.25f, 4.05f)
                curveToRelative(1.05f, 1.2f, 1.9f, 2.67f, 2.53f, 4.37f)
                curveToRelative(0.3f, 0.78f, -0.32f, 1.58f, -1.16f, 1.58f)
                curveToRelative(-0.56f, 0f, -1.05f, -0.37f, -1.25f, -0.89f)
                arcToRelative(11.3f, 11.3f, 0f, false, false, -2f, -3.41f)
                arcTo(9.47f, 9.47f, 0f, false, false, 32f, 10.5f)
                arcToRelative(9.47f, 9.47f, 0f, false, false, -7.37f, 3.2f)
                close()
            }
        }.build()
        return _TemperatureDegreeCelsius48!!
    }

@Suppress("ObjectPropertyName")
private var _TemperatureDegreeCelsius48: ImageVector? = null
