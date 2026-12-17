package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TemperatureDegreeFahrenheit48: ImageVector
    get() {
        if (_TemperatureDegreeFahrenheit48 != null) {
            return _TemperatureDegreeFahrenheit48!!
        }
        _TemperatureDegreeFahrenheit48 = ImageVector.Builder(
            name = "TemperatureDegreeFahrenheit48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 14.5f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(4f, -6.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 0f, 13f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 0f, -13f)
                close()
                moveToRelative(12.75f, 0f)
                curveTo(23.56f, 8f, 23f, 8.56f, 23f, 9.25f)
                verticalLineToRelative(29.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineTo(25f)
                horizontalLineToRelative(13.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(25.5f)
                verticalLineToRelative(-12f)
                horizontalLineToRelative(15.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-16.5f)
                close()
            }
        }.build()
        return _TemperatureDegreeFahrenheit48!!
    }

@Suppress("ObjectPropertyName")
private var _TemperatureDegreeFahrenheit48: ImageVector? = null
