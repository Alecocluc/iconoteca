package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ChatTeardropDots: ImageVector
    get() {
        if (_ChatTeardropDots != null) {
            return _ChatTeardropDots!!
        }
        _ChatTeardropDots = ImageVector.Builder(
            name = "ChatTeardropDots",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(132f, 26f)
                arcToRelative(98.11f, 98.11f, 0f, false, false, -98f, 98f)
                verticalLineToRelative(84.33f)
                arcTo(13.68f, 13.68f, 0f, false, false, 47.67f, 222f)
                horizontalLineTo(132f)
                arcToRelative(98f, 98f, 0f, false, false, 0f, -196f)
                close()
                moveToRelative(0f, 184f)
                horizontalLineTo(47.67f)
                arcTo(1.67f, 1.67f, 0f, false, true, 46f, 208.33f)
                verticalLineTo(124f)
                arcToRelative(86f, 86f, 0f, true, true, 86f, 86f)
                close()
                moveToRelative(10f, -82f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 142f, 128f)
                close()
                moveToRelative(-44f, 0f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 98f, 128f)
                close()
                moveToRelative(88f, 0f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 186f, 128f)
                close()
            }
        }.build()
        return _ChatTeardropDots!!
    }

@Suppress("ObjectPropertyName")
private var _ChatTeardropDots: ImageVector? = null
