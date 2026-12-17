package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TemperatureDegreeCelsius20: ImageVector
    get() {
        if (_TemperatureDegreeCelsius20 != null) {
            return _TemperatureDegreeCelsius20!!
        }
        _TemperatureDegreeCelsius20 = ImageVector.Builder(
            name = "TemperatureDegreeCelsius20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 7f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveToRelative(1.5f, -3f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveToRelative(6.18f, 2.64f)
                arcTo(4.7f, 4.7f, 0f, false, false, 9.5f, 10f)
                curveToRelative(0f, 1.5f, 0.48f, 2.62f, 1.18f, 3.36f)
                curveToRelative(0.7f, 0.73f, 1.7f, 1.14f, 2.82f, 1.14f)
                arcToRelative(3.83f, 3.83f, 0f, false, false, 3.18f, -1.59f)
                arcToRelative(0.91f, 0.91f, 0f, false, true, 0.74f, -0.41f)
                curveToRelative(0.56f, 0f, 0.94f, 0.56f, 0.65f, 1.04f)
                arcTo(5.27f, 5.27f, 0f, false, true, 13.5f, 16f)
                curveToRelative(-1.5f, 0f, -2.89f, -0.55f, -3.9f, -1.6f)
                arcTo(6.2f, 6.2f, 0f, false, true, 8f, 10f)
                arcToRelative(6.2f, 6.2f, 0f, false, true, 1.6f, -4.4f)
                arcTo(5.33f, 5.33f, 0f, false, true, 13.5f, 4f)
                arcToRelative(5.33f, 5.33f, 0f, false, true, 4.57f, 2.46f)
                curveToRelative(0.3f, 0.48f, -0.1f, 1.04f, -0.65f, 1.04f)
                arcToRelative(0.91f, 0.91f, 0f, false, true, -0.74f, -0.41f)
                arcTo(3.73f, 3.73f, 0f, false, false, 13.5f, 5.5f)
                curveToRelative(-1.13f, 0f, -2.11f, 0.4f, -2.82f, 1.14f)
                close()
            }
        }.build()
        return _TemperatureDegreeCelsius20!!
    }

@Suppress("ObjectPropertyName")
private var _TemperatureDegreeCelsius20: ImageVector? = null
