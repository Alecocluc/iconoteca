package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TemperatureDegreeCelsius32: ImageVector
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
                moveTo(4f, 10f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveToRelative(2.5f, -5f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, -10f)
                close()
                moveToRelative(10.53f, 4.57f)
                curveTo(15.83f, 10.94f, 15f, 13.07f, 15f, 16f)
                curveToRelative(0f, 2.94f, 0.83f, 5.06f, 2.03f, 6.43f)
                arcToRelative(6.12f, 6.12f, 0f, false, false, 4.72f, 2.07f)
                curveToRelative(1.87f, 0f, 3.52f, -0.71f, 4.72f, -2.07f)
                curveToRelative(0.4f, -0.45f, 0.75f, -0.98f, 1.04f, -1.59f)
                curveToRelative(0.24f, -0.5f, 0.72f, -0.84f, 1.27f, -0.84f)
                curveToRelative(0.86f, 0f, 1.48f, 0.82f, 1.13f, 1.6f)
                arcToRelative(9.68f, 9.68f, 0f, false, true, -1.56f, 2.48f)
                arcToRelative(8.62f, 8.62f, 0f, false, true, -6.6f, 2.92f)
                curveToRelative(-2.55f, 0f, -4.9f, -1f, -6.6f, -2.92f)
                curveToRelative(-1.69f, -1.92f, -2.65f, -4.68f, -2.65f, -8.08f)
                curveToRelative(0f, -3.4f, 0.96f, -6.16f, 2.65f, -8.08f)
                arcTo(8.62f, 8.62f, 0f, false, true, 21.75f, 5f)
                curveToRelative(2.55f, 0f, 4.9f, 1f, 6.6f, 2.92f)
                arcToRelative(9.68f, 9.68f, 0f, false, true, 1.56f, 2.47f)
                curveToRelative(0.35f, 0.79f, -0.27f, 1.61f, -1.13f, 1.61f)
                curveToRelative(-0.55f, 0f, -1.03f, -0.35f, -1.27f, -0.84f)
                arcToRelative(7.09f, 7.09f, 0f, false, false, -1.04f, -1.59f)
                arcToRelative(6.12f, 6.12f, 0f, false, false, -4.72f, -2.07f)
                curveToRelative(-1.87f, 0f, -3.52f, 0.71f, -4.72f, 2.07f)
                close()
            }
        }.build()
        return _TemperatureDegreeCelsius32!!
    }

@Suppress("ObjectPropertyName")
private var _TemperatureDegreeCelsius32: ImageVector? = null
