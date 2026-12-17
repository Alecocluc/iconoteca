package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TemperatureDegreeFahrenheit32: ImageVector
    get() {
        if (_TemperatureDegreeFahrenheit32 != null) {
            return _TemperatureDegreeFahrenheit32!!
        }
        _TemperatureDegreeFahrenheit32 = ImageVector.Builder(
            name = "TemperatureDegreeFahrenheit32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 10f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveTo(8f, 5f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, 10f)
                arcTo(5f, 5f, 0f, false, false, 8f, 5f)
                close()
                moveToRelative(8.75f, 0f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(19.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineTo(17f)
                horizontalLineToRelative(7.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(18f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(8.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-10f)
                close()
            }
        }.build()
        return _TemperatureDegreeFahrenheit32!!
    }

@Suppress("ObjectPropertyName")
private var _TemperatureDegreeFahrenheit32: ImageVector? = null
