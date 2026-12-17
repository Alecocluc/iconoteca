package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Imessage: ImageVector
    get() {
        if (_Imessage != null) {
            return _Imessage!!
        }
        _Imessage = ImageVector.Builder(
            name = "Imessage",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.285f, 0f)
                arcTo(5.273f, 5.273f, 0f, false, false, 0f, 5.285f)
                verticalLineToRelative(13.43f)
                arcTo(5.273f, 5.273f, 0f, false, false, 5.285f, 24f)
                horizontalLineToRelative(13.43f)
                arcTo(5.273f, 5.273f, 0f, false, false, 24f, 18.715f)
                verticalLineTo(5.285f)
                arcTo(5.273f, 5.273f, 0f, false, false, 18.715f, 0f)
                close()
                moveTo(12f, 4.154f)
                arcToRelative(8.809f, 7.337f, 0f, false, true, 8.809f, 7.338f)
                arcTo(8.809f, 7.337f, 0f, false, true, 12f, 18.828f)
                arcToRelative(8.809f, 7.337f, 0f, false, true, -2.492f, -0.303f)
                arcTo(8.656f, 7.337f, 0f, false, true, 5.93f, 19.93f)
                arcToRelative(9.929f, 7.337f, 0f, false, false, 1.54f, -2.155f)
                arcToRelative(8.809f, 7.337f, 0f, false, true, -4.279f, -6.283f)
                arcTo(8.809f, 7.337f, 0f, false, true, 12f, 4.154f)
            }
        }.build()
        return _Imessage!!
    }

@Suppress("ObjectPropertyName")
private var _Imessage: ImageVector? = null
