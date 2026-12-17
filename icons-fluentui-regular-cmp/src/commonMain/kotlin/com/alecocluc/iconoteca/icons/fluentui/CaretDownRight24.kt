package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CaretDownRight24: ImageVector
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
                moveToRelative(16.5f, 7.81f)
                lineToRelative(-8.69f, 8.7f)
                horizontalLineToRelative(8.44f)
                curveToRelative(0.14f, -0.01f, 0.25f, -0.12f, 0.25f, -0.26f)
                verticalLineTo(7.81f)
                close()
                moveToRelative(-0.63f, -1.49f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.13f, 0.89f)
                verticalLineToRelative(9.04f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(7.21f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -0.89f, -2.13f)
                lineToRelative(9.55f, -9.55f)
                close()
            }
        }.build()
        return _CaretDownRight24!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDownRight24: ImageVector? = null
