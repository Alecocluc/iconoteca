package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CaretDownRight20: ImageVector
    get() {
        if (_CaretDownRight20 != null) {
            return _CaretDownRight20!!
        }
        _CaretDownRight20 = ImageVector.Builder(
            name = "CaretDownRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 5.96f)
                arcToRelative(1f, 1f, 0f, false, false, -1.7f, -0.71f)
                lineToRelative(-8.05f, 8.04f)
                arcToRelative(1f, 1f, 0f, false, false, 0.7f, 1.71f)
                horizontalLineToRelative(7.55f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(5.96f)
                close()
            }
        }.build()
        return _CaretDownRight20!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDownRight20: ImageVector? = null
