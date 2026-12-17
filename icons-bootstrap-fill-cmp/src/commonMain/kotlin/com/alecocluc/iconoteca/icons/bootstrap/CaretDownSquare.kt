package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Fill.CaretDownSquare: ImageVector
    get() {
        if (_CaretDownSquare != null) {
            return _CaretDownSquare!!
        }
        _CaretDownSquare = ImageVector.Builder(
            name = "CaretDownSquare",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 2f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(2f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
                moveToRelative(4f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.374f, 0.832f)
                lineToRelative(4f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.748f, 0f)
                lineToRelative(4f, -4.5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 12f, 6f)
                close()
            }
        }.build()
        return _CaretDownSquare!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDownSquare: ImageVector? = null
