package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Avm: ImageVector
    get() {
        if (_Avm != null) {
            return _Avm!!
        }
        _Avm = ImageVector.Builder(
            name = "Avm",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(19.501f, 11.786f)
                lineToRelative(-0.003f, -4.823f)
                lineToRelative(-10.9f, 11.925f)
                horizontalLineToRelative(3.172f)
                lineToRelative(5.481f, -6.07f)
                verticalLineToRelative(4.864f)
                lineToRelative(4.321f, -4.783f)
                verticalLineToRelative(3.657f)
                horizontalLineTo(24f)
                verticalLineTo(6.86f)
                close()
                moveToRelative(-2.643f, -6.675f)
                lineToRelative(-5.267f, 5.87f)
                verticalLineTo(7.443f)
                horizontalLineTo(9.345f)
                verticalLineToRelative(9.38f)
                lineTo(20.049f, 5.111f)
                close()
                moveTo(0f, 16.556f)
                horizontalLineToRelative(3.148f)
                lineToRelative(2.924f, -3.25f)
                verticalLineToRelative(3.25f)
                horizontalLineTo(8.41f)
                verticalLineToRelative(-9.21f)
                close()
            }
        }.build()
        return _Avm!!
    }

@Suppress("ObjectPropertyName")
private var _Avm: ImageVector? = null
