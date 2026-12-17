package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Atlasos: ImageVector
    get() {
        if (_Atlasos != null) {
            return _Atlasos!!
        }
        _Atlasos = ImageVector.Builder(
            name = "Atlasos",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12f, 1.608f)
                lineToRelative(12f, 20.785f)
                horizontalLineTo(0f)
                lineToRelative(2.537f, -4.394f)
                horizontalLineToRelative(13.852f)
                lineTo(12f, 10.396f)
                lineToRelative(-1.844f, 3.193f)
                horizontalLineTo(5.082f)
                close()
            }
        }.build()
        return _Atlasos!!
    }

@Suppress("ObjectPropertyName")
private var _Atlasos: ImageVector? = null
