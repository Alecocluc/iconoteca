package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CaretDownRight12: ImageVector
    get() {
        if (_CaretDownRight12 != null) {
            return _CaretDownRight12!!
        }
        _CaretDownRight12 = ImageVector.Builder(
            name = "CaretDownRight12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 3.96f)
                arcToRelative(1f, 1f, 0f, false, false, -1.7f, -0.7f)
                lineTo(3.25f, 7.3f)
                arcTo(1f, 1f, 0f, false, false, 3.96f, 9f)
                horizontalLineTo(7.5f)
                curveTo(8.33f, 9f, 9f, 8.34f, 9f, 7.5f)
                verticalLineTo(3.97f)
                close()
            }
        }.build()
        return _CaretDownRight12!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDownRight12: ImageVector? = null
