package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TemperatureDegreeCelsius48: ImageVector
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
                moveTo(6f, 15f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(4f, -7f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, -14f)
                close()
                moveToRelative(15.13f, 6.07f)
                curveTo(23.27f, 16.12f, 22f, 19.35f, 22f, 24f)
                curveToRelative(0f, 4.65f, 1.27f, 7.88f, 3.13f, 9.93f)
                arcTo(9.65f, 9.65f, 0f, false, false, 32.5f, 37f)
                arcToRelative(9.65f, 9.65f, 0f, false, false, 9.21f, -5.97f)
                curveToRelative(0.27f, -0.6f, 0.85f, -1.03f, 1.51f, -1.03f)
                curveToRelative(1.02f, 0f, 1.76f, 0.98f, 1.38f, 1.92f)
                arcTo(12.64f, 12.64f, 0f, false, true, 32.5f, 40f)
                curveToRelative(-3.68f, 0f, -7.1f, -1.3f, -9.6f, -4.06f)
                curveTo(20.42f, 33.2f, 19f, 29.18f, 19f, 24f)
                reflectiveCurveToRelative(1.42f, -9.2f, 3.9f, -11.94f)
                arcTo(12.64f, 12.64f, 0f, false, true, 32.5f, 8f)
                arcToRelative(12.64f, 12.64f, 0f, false, true, 12.1f, 8.08f)
                curveToRelative(0.38f, 0.94f, -0.36f, 1.92f, -1.38f, 1.92f)
                curveToRelative(-0.66f, 0f, -1.24f, -0.43f, -1.5f, -1.03f)
                arcTo(9.65f, 9.65f, 0f, false, false, 32.5f, 11f)
                arcToRelative(9.65f, 9.65f, 0f, false, false, -7.38f, 3.07f)
                close()
            }
        }.build()
        return _TemperatureDegreeCelsius48!!
    }

@Suppress("ObjectPropertyName")
private var _TemperatureDegreeCelsius48: ImageVector? = null
