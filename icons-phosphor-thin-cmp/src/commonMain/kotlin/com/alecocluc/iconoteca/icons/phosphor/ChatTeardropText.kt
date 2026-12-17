package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ChatTeardropText: ImageVector
    get() {
        if (_ChatTeardropText != null) {
            return _ChatTeardropText!!
        }
        _ChatTeardropText = ImageVector.Builder(
            name = "ChatTeardropText",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(164f, 112f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(64f)
                arcTo(4f, 4f, 0f, false, true, 164f, 112f)
                close()
                moveToRelative(-4f, 28f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(68f, -16f)
                arcToRelative(96.11f, 96.11f, 0f, false, true, -96f, 96f)
                horizontalLineTo(47.67f)
                arcTo(11.68f, 11.68f, 0f, false, true, 36f, 208.33f)
                verticalLineTo(124f)
                arcToRelative(96f, 96f, 0f, false, true, 192f, 0f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(88f, 88f, 0f, false, false, -176f, 0f)
                verticalLineToRelative(84.33f)
                arcTo(3.67f, 3.67f, 0f, false, false, 47.67f, 212f)
                horizontalLineTo(132f)
                arcTo(88.1f, 88.1f, 0f, false, false, 220f, 124f)
                close()
            }
        }.build()
        return _ChatTeardropText!!
    }

@Suppress("ObjectPropertyName")
private var _ChatTeardropText: ImageVector? = null
