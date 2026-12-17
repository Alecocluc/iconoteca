package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TemperatureDegreeCelsius24: ImageVector
    get() {
        if (_TemperatureDegreeCelsius24 != null) {
            return _TemperatureDegreeCelsius24!!
        }
        _TemperatureDegreeCelsius24 = ImageVector.Builder(
            name = "TemperatureDegreeCelsius24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 8f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveToRelative(1.5f, -3f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveToRelative(6.85f, 2.87f)
                curveToRelative(-0.8f, 0.9f, -1.35f, 2.28f, -1.35f, 4.13f)
                reflectiveCurveToRelative(0.54f, 3.23f, 1.35f, 4.13f)
                curveToRelative(0.8f, 0.89f, 1.9f, 1.37f, 3.15f, 1.37f)
                arcToRelative(4.13f, 4.13f, 0f, false, false, 3.89f, -2.5f)
                curveToRelative(0.14f, -0.3f, 0.43f, -0.5f, 0.76f, -0.5f)
                curveToRelative(0.51f, 0f, 0.89f, 0.5f, 0.68f, 0.97f)
                arcTo(5.63f, 5.63f, 0f, false, true, 15.5f, 19f)
                arcToRelative(5.63f, 5.63f, 0f, false, true, -4.27f, -1.88f)
                arcTo(7.53f, 7.53f, 0f, false, true, 9.5f, 12f)
                curveToRelative(0f, -2.15f, 0.63f, -3.9f, 1.73f, -5.12f)
                arcTo(5.63f, 5.63f, 0f, false, true, 15.5f, 5f)
                arcToRelative(5.63f, 5.63f, 0f, false, true, 5.33f, 3.53f)
                curveToRelative(0.2f, 0.48f, -0.17f, 0.97f, -0.68f, 0.97f)
                arcToRelative(0.85f, 0.85f, 0f, false, true, -0.76f, -0.5f)
                arcToRelative(4.13f, 4.13f, 0f, false, false, -3.89f, -2.5f)
                curveToRelative(-1.25f, 0f, -2.35f, 0.48f, -3.15f, 1.37f)
                close()
            }
        }.build()
        return _TemperatureDegreeCelsius24!!
    }

@Suppress("ObjectPropertyName")
private var _TemperatureDegreeCelsius24: ImageVector? = null
