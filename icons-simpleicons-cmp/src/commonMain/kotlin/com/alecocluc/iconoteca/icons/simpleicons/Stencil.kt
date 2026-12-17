package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Stencil: ImageVector
    get() {
        if (_Stencil != null) {
            return _Stencil!!
        }
        _Stencil = ImageVector.Builder(
            name = "Stencil",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.85f, 15.66f)
                horizontalLineToRelative(9.25f)
                lineToRelative(-5f, 5.34f)
                horizontalLineTo(3.9f)
                close()
                moveTo(24f, 9.328f)
                horizontalLineTo(4.997f)
                lineTo(0f, 14.672f)
                horizontalLineToRelative(19.003f)
                close()
                moveTo(10.884f, 3f)
                horizontalLineTo(20.1f)
                lineToRelative(-4.977f, 5.34f)
                horizontalLineTo(5.9f)
                close()
            }
        }.build()
        return _Stencil!!
    }

@Suppress("ObjectPropertyName")
private var _Stencil: ImageVector? = null
