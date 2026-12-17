package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Lospec: ImageVector
    get() {
        if (_Lospec != null) {
            return _Lospec!!
        }
        _Lospec = ImageVector.Builder(
            name = "Lospec",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.23f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(15.541f)
                verticalLineToRelative(-8.4004f)
                horizontalLineToRelative(-7.1719f)
                verticalLineToRelative(3.5996f)
                horizontalLineTo(11.402f)
                verticalLineTo(0f)
                close()
            }
        }.build()
        return _Lospec!!
    }

@Suppress("ObjectPropertyName")
private var _Lospec: ImageVector? = null
