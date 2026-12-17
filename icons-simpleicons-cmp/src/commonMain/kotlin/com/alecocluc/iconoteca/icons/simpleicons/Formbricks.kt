package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Formbricks: ImageVector
    get() {
        if (_Formbricks != null) {
            return _Formbricks!!
        }
        _Formbricks = ImageVector.Builder(
            name = "Formbricks",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.658f, 0f)
                arcToRelative(5.714f, 5.714f, 0f, false, false, -5.715f, 5.714f)
                verticalLineToRelative(1.532f)
                horizontalLineToRelative(14.49f)
                arcToRelative(3.623f, 3.623f, 0f, false, false, 0f, -7.246f)
                close()
                moveTo(2.943f, 8.377f)
                verticalLineToRelative(7.246f)
                horizontalLineToRelative(14.49f)
                arcToRelative(3.623f, 3.623f, 0f, false, false, 0f, -7.246f)
                close()
                moveToRelative(0f, 8.377f)
                verticalLineToRelative(3.623f)
                arcToRelative(3.623f, 3.623f, 0f, false, false, 7.246f, 0f)
                verticalLineToRelative(-3.623f)
                close()
            }
        }.build()
        return _Formbricks!!
    }

@Suppress("ObjectPropertyName")
private var _Formbricks: ImageVector? = null
