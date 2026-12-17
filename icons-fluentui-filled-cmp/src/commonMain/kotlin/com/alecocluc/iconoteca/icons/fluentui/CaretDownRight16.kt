package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CaretDownRight16: ImageVector
    get() {
        if (_CaretDownRight16 != null) {
            return _CaretDownRight16!!
        }
        _CaretDownRight16 = ImageVector.Builder(
            name = "CaretDownRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 4.96f)
                arcToRelative(1f, 1f, 0f, false, false, -1.7f, -0.71f)
                lineToRelative(-6.05f, 6.04f)
                arcToRelative(1f, 1f, 0f, false, false, 0.7f, 1.71f)
                horizontalLineToRelative(5.55f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(4.96f)
                close()
            }
        }.build()
        return _CaretDownRight16!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDownRight16: ImageVector? = null
