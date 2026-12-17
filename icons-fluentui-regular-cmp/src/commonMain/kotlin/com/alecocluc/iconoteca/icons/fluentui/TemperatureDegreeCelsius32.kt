package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TemperatureDegreeCelsius32: ImageVector
    get() {
        if (_TemperatureDegreeCelsius32 != null) {
            return _TemperatureDegreeCelsius32!!
        }
        _TemperatureDegreeCelsius32 = ImageVector.Builder(
            name = "TemperatureDegreeCelsius32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 9.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveTo(6.5f, 5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, -9f)
                close()
                moveToRelative(9.6f, 4.21f)
                curveTo(14.84f, 10.68f, 14f, 12.93f, 14f, 16f)
                reflectiveCurveToRelative(0.84f, 5.32f, 2.1f, 6.79f)
                arcTo(6.3f, 6.3f, 0f, false, false, 21f, 25f)
                arcToRelative(6.3f, 6.3f, 0f, false, false, 4.9f, -2.21f)
                curveToRelative(0.5f, -0.58f, 0.92f, -1.27f, 1.26f, -2.1f)
                curveToRelative(0.17f, -0.4f, 0.56f, -0.69f, 1f, -0.69f)
                curveToRelative(0.68f, 0f, 1.17f, 0.64f, 0.93f, 1.27f)
                arcToRelative(9.82f, 9.82f, 0f, false, true, -1.67f, 2.82f)
                arcTo(8.29f, 8.29f, 0f, false, true, 21f, 27f)
                curveToRelative(-2.49f, 0f, -4.77f, -1f, -6.42f, -2.91f)
                curveTo(12.95f, 22.18f, 12f, 19.43f, 12f, 16f)
                curveToRelative(0f, -3.43f, 0.95f, -6.18f, 2.58f, -8.09f)
                arcTo(8.3f, 8.3f, 0f, false, true, 21f, 5f)
                curveToRelative(2.49f, 0f, 4.77f, 1f, 6.42f, 2.91f)
                curveToRelative(0.68f, 0.8f, 1.24f, 1.74f, 1.67f, 2.82f)
                curveToRelative(0.24f, 0.63f, -0.25f, 1.27f, -0.93f, 1.27f)
                arcToRelative(1.1f, 1.1f, 0f, false, true, -1f, -0.7f)
                arcToRelative(7.76f, 7.76f, 0f, false, false, -1.26f, -2.09f)
                arcTo(6.3f, 6.3f, 0f, false, false, 21f, 7f)
                arcToRelative(6.3f, 6.3f, 0f, false, false, -4.9f, 2.21f)
                close()
            }
        }.build()
        return _TemperatureDegreeCelsius32!!
    }

@Suppress("ObjectPropertyName")
private var _TemperatureDegreeCelsius32: ImageVector? = null
