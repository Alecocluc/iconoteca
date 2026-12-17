package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Linuxfoundation: ImageVector
    get() {
        if (_Linuxfoundation != null) {
            return _Linuxfoundation!!
        }
        _Linuxfoundation = ImageVector.Builder(
            name = "Linuxfoundation",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.8f, 19.2f)
                horizontalLineToRelative(9.6f)
                verticalLineTo(24f)
                horizontalLineTo(0f)
                verticalLineTo(9.6f)
                horizontalLineToRelative(4.8f)
                verticalLineToRelative(9.6f)
                close()
                moveTo(0f, 0f)
                verticalLineToRelative(7.2f)
                horizontalLineToRelative(4.8f)
                verticalLineTo(4.822f)
                horizontalLineToRelative(14.4f)
                verticalLineTo(19.2f)
                horizontalLineToRelative(-2.4f)
                verticalLineTo(24f)
                horizontalLineTo(24f)
                verticalLineTo(0f)
                horizontalLineTo(0f)
                close()
            }
        }.build()
        return _Linuxfoundation!!
    }

@Suppress("ObjectPropertyName")
private var _Linuxfoundation: ImageVector? = null
