package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TemperatureDegreeCelsius28: ImageVector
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
                moveTo(4f, 9f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveToRelative(2f, -4f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(8.65f, 3.65f)
                curveTo(13.68f, 9.75f, 13f, 11.5f, 13f, 14f)
                curveToRelative(0f, 2.5f, 0.68f, 4.25f, 1.65f, 5.35f)
                arcTo(4.98f, 4.98f, 0f, false, false, 18.5f, 21f)
                arcToRelative(4.98f, 4.98f, 0f, false, false, 4.4f, -2.41f)
                curveToRelative(0.22f, -0.35f, 0.58f, -0.59f, 1f, -0.59f)
                curveToRelative(0.72f, 0f, 1.23f, 0.72f, 0.87f, 1.36f)
                arcTo(6.98f, 6.98f, 0f, false, true, 18.5f, 23f)
                arcToRelative(6.98f, 6.98f, 0f, false, true, -5.35f, -2.33f)
                curveTo(11.78f, 19.12f, 11f, 16.86f, 11f, 14f)
                reflectiveCurveToRelative(0.78f, -5.12f, 2.15f, -6.67f)
                arcTo(6.98f, 6.98f, 0f, false, true, 18.5f, 5f)
                curveToRelative(2.05f, 0f, 3.96f, 0.76f, 5.35f, 2.33f)
                curveToRelative(0.6f, 0.67f, 1.08f, 1.49f, 1.44f, 2.43f)
                curveToRelative(0.24f, 0.62f, -0.26f, 1.24f, -0.92f, 1.24f)
                curveToRelative(-0.46f, 0f, -0.85f, -0.3f, -1.02f, -0.72f)
                arcTo(4.98f, 4.98f, 0f, false, false, 18.5f, 7f)
                curveToRelative(-1.54f, 0f, -2.88f, 0.56f, -3.85f, 1.65f)
                close()
            }
        }.build()
        return _TemperatureDegreeCelsius28!!
    }

@Suppress("ObjectPropertyName")
private var _TemperatureDegreeCelsius28: ImageVector? = null
