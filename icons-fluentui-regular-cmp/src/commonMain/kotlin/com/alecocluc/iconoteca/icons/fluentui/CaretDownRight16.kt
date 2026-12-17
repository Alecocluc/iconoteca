package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CaretDownRight16: ImageVector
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
                moveTo(10.3f, 4.25f)
                arcToRelative(1f, 1f, 0f, false, true, 1.7f, 0.7f)
                verticalLineToRelative(5.55f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(4.96f)
                arcToRelative(1f, 1f, 0f, false, true, -0.71f, -1.7f)
                lineToRelative(6.04f, -6.05f)
                close()
                moveToRelative(0.7f, 0.7f)
                lineTo(4.96f, 11f)
                horizontalLineToRelative(5.54f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(4.96f)
                close()
            }
        }.build()
        return _CaretDownRight16!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDownRight16: ImageVector? = null
