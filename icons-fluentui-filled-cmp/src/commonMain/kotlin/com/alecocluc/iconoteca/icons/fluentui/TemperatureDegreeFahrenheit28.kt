package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TemperatureDegreeFahrenheit28: ImageVector
    get() {
        if (_TemperatureDegreeFahrenheit28 != null) {
            return _TemperatureDegreeFahrenheit28!!
        }
        _TemperatureDegreeFahrenheit28 = ImageVector.Builder(
            name = "TemperatureDegreeFahrenheit28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 9f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveToRelative(2f, -4f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(7f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(16f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-7f)
                verticalLineTo(7f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-9f)
                close()
            }
        }.build()
        return _TemperatureDegreeFahrenheit28!!
    }

@Suppress("ObjectPropertyName")
private var _TemperatureDegreeFahrenheit28: ImageVector? = null
