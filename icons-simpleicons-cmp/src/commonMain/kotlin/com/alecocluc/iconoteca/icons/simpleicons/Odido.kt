package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Odido: ImageVector
    get() {
        if (_Odido != null) {
            return _Odido!!
        }
        _Odido = ImageVector.Builder(
            name = "Odido",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.923f, 15.077f)
                arcToRelative(3.077f, 3.077f, 0f, true, false, 0f, -6.154f)
                arcToRelative(3.077f, 3.077f, 0f, false, false, 0f, 6.154f)
                moveToRelative(-17.846f, 0f)
                arcToRelative(3.077f, 3.077f, 0f, true, false, 0f, -6.154f)
                arcToRelative(3.077f, 3.077f, 0f, false, false, 0f, 6.154f)
                moveToRelative(3.692f, 0f)
                arcToRelative(3.077f, 3.077f, 0f, false, false, 0f, -6.154f)
                close()
                moveToRelative(10.462f, 0f)
                arcToRelative(3.077f, 3.077f, 0f, false, true, 0f, -6.154f)
                close()
                moveToRelative(-3.693f, -6.154f)
                horizontalLineToRelative(-3.077f)
                verticalLineToRelative(6.154f)
                horizontalLineToRelative(3.077f)
                close()
            }
        }.build()
        return _Odido!!
    }

@Suppress("ObjectPropertyName")
private var _Odido: ImageVector? = null
