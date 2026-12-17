package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TemperatureDegreeCelsius24: ImageVector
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
                moveTo(4f, 8.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveTo(5.5f, 5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveToRelative(7.71f, 3.22f)
                arcTo(5.56f, 5.56f, 0f, false, false, 12f, 12f)
                curveToRelative(0f, 1.73f, 0.5f, 2.97f, 1.21f, 3.78f)
                curveToRelative(0.7f, 0.8f, 1.68f, 1.22f, 2.79f, 1.22f)
                arcToRelative(3.64f, 3.64f, 0f, false, false, 3.25f, -1.86f)
                curveToRelative(0.22f, -0.37f, 0.6f, -0.64f, 1.03f, -0.64f)
                curveToRelative(0.7f, 0f, 1.2f, 0.68f, 0.89f, 1.3f)
                arcTo(5.63f, 5.63f, 0f, false, true, 16f, 19f)
                arcToRelative(5.63f, 5.63f, 0f, false, true, -4.28f, -1.9f)
                arcTo(7.54f, 7.54f, 0f, false, true, 10f, 12f)
                curveToRelative(0f, -2.11f, 0.62f, -3.87f, 1.72f, -5.1f)
                arcTo(5.63f, 5.63f, 0f, false, true, 16f, 5f)
                arcToRelative(5.63f, 5.63f, 0f, false, true, 5.17f, 3.2f)
                curveToRelative(0.31f, 0.62f, -0.2f, 1.3f, -0.9f, 1.3f)
                curveToRelative(-0.43f, 0f, -0.8f, -0.27f, -1.02f, -0.64f)
                arcTo(3.64f, 3.64f, 0f, false, false, 16f, 7f)
                curveToRelative(-1.1f, 0f, -2.08f, 0.43f, -2.79f, 1.22f)
                close()
            }
        }.build()
        return _TemperatureDegreeCelsius24!!
    }

@Suppress("ObjectPropertyName")
private var _TemperatureDegreeCelsius24: ImageVector? = null
