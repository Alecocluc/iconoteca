package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CaretDownRight12: ImageVector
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
                moveTo(7.3f, 3.26f)
                arcToRelative(1f, 1f, 0f, false, true, 1.7f, 0.7f)
                verticalLineToRelative(3.55f)
                curveTo(9f, 8.33f, 8.33f, 9f, 7.5f, 9f)
                horizontalLineTo(3.96f)
                arcToRelative(1f, 1f, 0f, false, true, -0.7f, -1.71f)
                lineTo(7.3f, 3.26f)
                close()
                moveToRelative(0.7f, 0.7f)
                lineTo(3.96f, 8.01f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(3.96f)
                close()
            }
        }.build()
        return _CaretDownRight12!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDownRight12: ImageVector? = null
