package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TemperatureDegreeCelsius20: ImageVector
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
                moveTo(3f, 6.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveTo(4.5f, 4f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveToRelative(5.51f, 2.28f)
                arcTo(5.38f, 5.38f, 0f, false, false, 8.75f, 10f)
                curveToRelative(0f, 1.65f, 0.5f, 2.9f, 1.26f, 3.72f)
                arcTo(3.97f, 3.97f, 0f, false, false, 13f, 15f)
                arcToRelative(3.97f, 3.97f, 0f, false, false, 3.63f, -2.2f)
                curveToRelative(0.1f, -0.18f, 0.28f, -0.3f, 0.49f, -0.3f)
                curveToRelative(0.35f, 0f, 0.6f, 0.35f, 0.44f, 0.68f)
                arcTo(4.97f, 4.97f, 0f, false, true, 13f, 16f)
                arcToRelative(4.97f, 4.97f, 0f, false, true, -3.73f, -1.6f)
                arcTo(6.37f, 6.37f, 0f, false, true, 7.75f, 10f)
                curveToRelative(0f, -1.85f, 0.56f, -3.35f, 1.52f, -4.4f)
                arcTo(4.97f, 4.97f, 0f, false, true, 13f, 4f)
                arcToRelative(4.97f, 4.97f, 0f, false, true, 4.56f, 2.82f)
                curveToRelative(0.16f, 0.33f, -0.09f, 0.68f, -0.44f, 0.68f)
                curveToRelative(-0.21f, 0f, -0.4f, -0.12f, -0.5f, -0.3f)
                arcTo(3.97f, 3.97f, 0f, false, false, 13f, 5f)
                curveToRelative(-1.17f, 0f, -2.22f, 0.45f, -2.98f, 1.28f)
                close()
            }
        }.build()
        return _TemperatureDegreeCelsius20!!
    }

@Suppress("ObjectPropertyName")
private var _TemperatureDegreeCelsius20: ImageVector? = null
