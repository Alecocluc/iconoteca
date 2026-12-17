package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TemperatureDegreeCelsius16: ImageVector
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
                moveTo(2.5f, 5.5f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
                moveToRelative(1f, -2.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveTo(11f, 4.5f)
                curveTo(9.4f, 4.5f, 8f, 5.76f, 8f, 8f)
                reflectiveCurveToRelative(1.4f, 3.5f, 3f, 3.5f)
                curveToRelative(0.88f, 0f, 1.7f, -0.38f, 2.26f, -1.1f)
                curveToRelative(0.18f, -0.23f, 0.45f, -0.4f, 0.74f, -0.4f)
                curveToRelative(0.57f, 0f, 0.96f, 0.56f, 0.65f, 1.04f)
                arcTo(4.3f, 4.3f, 0f, false, true, 11f, 13f)
                curveToRelative(-2.54f, 0f, -4.5f, -2.05f, -4.5f, -5f)
                reflectiveCurveTo(8.46f, 3f, 11f, 3f)
                arcToRelative(4.3f, 4.3f, 0f, false, true, 3.65f, 1.96f)
                curveToRelative(0.3f, 0.48f, -0.08f, 1.04f, -0.65f, 1.04f)
                arcToRelative(0.96f, 0.96f, 0f, false, true, -0.74f, -0.4f)
                arcTo(2.83f, 2.83f, 0f, false, false, 11f, 4.5f)
                close()
            }
        }.build()
        return _TemperatureDegreeCelsius16!!
    }

@Suppress("ObjectPropertyName")
private var _TemperatureDegreeCelsius16: ImageVector? = null
