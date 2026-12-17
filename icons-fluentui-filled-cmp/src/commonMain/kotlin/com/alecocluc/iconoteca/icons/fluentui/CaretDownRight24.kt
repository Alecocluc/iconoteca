package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CaretDownRight24: ImageVector
    get() {
        if (_CaretDownRight24 != null) {
            return _CaretDownRight24!!
        }
        _CaretDownRight24 = ImageVector.Builder(
            name = "CaretDownRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 7.2f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.13f, -0.88f)
                lineToRelative(-9.55f, 9.55f)
                curveToRelative(-0.78f, 0.78f, -0.23f, 2.13f, 0.89f, 2.13f)
                horizontalLineToRelative(9.04f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(7.21f)
                close()
            }
        }.build()
        return _CaretDownRight24!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDownRight24: ImageVector? = null
