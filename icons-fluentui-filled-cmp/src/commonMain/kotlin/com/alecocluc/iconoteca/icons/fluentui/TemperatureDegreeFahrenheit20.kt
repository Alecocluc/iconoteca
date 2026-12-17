package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TemperatureDegreeFahrenheit20: ImageVector
    get() {
        if (_TemperatureDegreeFahrenheit20 != null) {
            return _TemperatureDegreeFahrenheit20!!
        }
        _TemperatureDegreeFahrenheit20 = ImageVector.Builder(
            name = "TemperatureDegreeFahrenheit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 7f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveTo(5f, 4f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveToRelative(5.75f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(10.5f)
                horizontalLineToRelative(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(11.5f)
                verticalLineTo(5.5f)
                horizontalLineToRelative(5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-6f)
                close()
            }
        }.build()
        return _TemperatureDegreeFahrenheit20!!
    }

@Suppress("ObjectPropertyName")
private var _TemperatureDegreeFahrenheit20: ImageVector? = null
