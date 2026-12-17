package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TemperatureDegreeCelsius28: ImageVector
    get() {
        if (_TemperatureDegreeCelsius28 != null) {
            return _TemperatureDegreeCelsius28!!
        }
        _TemperatureDegreeCelsius28 = ImageVector.Builder(
            name = "TemperatureDegreeCelsius28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 8.5f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveTo(6f, 5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveToRelative(7.79f, 3.3f)
                arcTo(5.48f, 5.48f, 0f, false, true, 18f, 6.5f)
                curveToRelative(1.67f, 0f, 3.15f, 0.6f, 4.21f, 1.8f)
                curveToRelative(0.5f, 0.56f, 0.93f, 1.28f, 1.24f, 2.15f)
                curveToRelative(0.12f, 0.32f, 0.41f, 0.55f, 0.76f, 0.55f)
                curveToRelative(0.49f, 0f, 0.86f, -0.46f, 0.7f, -0.93f)
                arcToRelative(7.96f, 7.96f, 0f, false, false, -1.58f, -2.77f)
                arcTo(6.98f, 6.98f, 0f, false, false, 18f, 5f)
                curveToRelative(-2.05f, 0f, -3.95f, 0.75f, -5.33f, 2.3f)
                curveToRelative(-1.38f, 1.54f, -2.17f, 3.8f, -2.17f, 6.7f)
                curveToRelative(0f, 2.9f, 0.8f, 5.16f, 2.17f, 6.7f)
                arcTo(6.98f, 6.98f, 0f, false, false, 18f, 23f)
                arcToRelative(6.98f, 6.98f, 0f, false, false, 6.46f, -4f)
                curveToRelative(0.24f, -0.47f, -0.14f, -1f, -0.67f, -1f)
                arcToRelative(0.84f, 0.84f, 0f, false, false, -0.73f, 0.46f)
                arcTo(5.48f, 5.48f, 0f, false, true, 18f, 21.5f)
                curveToRelative(-1.67f, 0f, -3.15f, -0.6f, -4.21f, -1.8f)
                curveTo(12.72f, 18.5f, 12f, 16.63f, 12f, 14f)
                curveToRelative(0f, -2.63f, 0.72f, -4.5f, 1.79f, -5.7f)
                close()
            }
        }.build()
        return _TemperatureDegreeCelsius28!!
    }

@Suppress("ObjectPropertyName")
private var _TemperatureDegreeCelsius28: ImageVector? = null
