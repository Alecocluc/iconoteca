package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TemperatureDegreeCelsius16: ImageVector
    get() {
        if (_TemperatureDegreeCelsius16 != null) {
            return _TemperatureDegreeCelsius16!!
        }
        _TemperatureDegreeCelsius16 = ImageVector.Builder(
            name = "TemperatureDegreeCelsius16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.5f, 5f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
                moveToRelative(1f, -2f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveToRelative(7f, 1f)
                curveTo(8.6f, 4f, 7f, 5.5f, 7f, 8f)
                reflectiveCurveToRelative(1.6f, 4f, 3.5f, 4f)
                curveToRelative(1.21f, 0f, 2.3f, -0.6f, 2.94f, -1.7f)
                curveToRelative(0.1f, -0.18f, 0.28f, -0.3f, 0.48f, -0.3f)
                curveToRelative(0.36f, 0f, 0.62f, 0.36f, 0.44f, 0.68f)
                arcTo(4.31f, 4.31f, 0f, false, true, 10.5f, 13f)
                curveTo(7.98f, 13f, 6f, 10.99f, 6f, 8f)
                reflectiveCurveToRelative(1.98f, -5f, 4.5f, -5f)
                curveToRelative(1.66f, 0f, 3.08f, 0.87f, 3.86f, 2.32f)
                curveToRelative(0.18f, 0.32f, -0.08f, 0.68f, -0.44f, 0.68f)
                arcToRelative(0.57f, 0.57f, 0f, false, true, -0.48f, -0.3f)
                arcTo(3.33f, 3.33f, 0f, false, false, 10.5f, 4f)
                close()
            }
        }.build()
        return _TemperatureDegreeCelsius16!!
    }

@Suppress("ObjectPropertyName")
private var _TemperatureDegreeCelsius16: ImageVector? = null
