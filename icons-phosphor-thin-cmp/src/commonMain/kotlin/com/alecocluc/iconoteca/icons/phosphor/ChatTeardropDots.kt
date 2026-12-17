package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ChatTeardropDots: ImageVector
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
                moveTo(132f, 28f)
                arcToRelative(96.11f, 96.11f, 0f, false, false, -96f, 96f)
                verticalLineToRelative(84.33f)
                arcTo(11.68f, 11.68f, 0f, false, false, 47.67f, 220f)
                horizontalLineTo(132f)
                arcToRelative(96f, 96f, 0f, false, false, 0f, -192f)
                close()
                moveToRelative(0f, 184f)
                horizontalLineTo(47.67f)
                arcTo(3.67f, 3.67f, 0f, false, true, 44f, 208.33f)
                verticalLineTo(124f)
                arcToRelative(88f, 88f, 0f, true, true, 88f, 88f)
                close()
                moveToRelative(8f, -84f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 140f, 128f)
                close()
                moveToRelative(-44f, 0f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 96f, 128f)
                close()
                moveToRelative(88f, 0f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 184f, 128f)
                close()
            }
        }.build()
        return _ChatTeardropDots!!
    }

@Suppress("ObjectPropertyName")
private var _ChatTeardropDots: ImageVector? = null
