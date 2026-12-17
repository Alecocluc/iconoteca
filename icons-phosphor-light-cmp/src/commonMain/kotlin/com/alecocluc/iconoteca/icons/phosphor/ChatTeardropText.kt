package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ChatTeardropText: ImageVector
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
                moveTo(166f, 112f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(64f)
                arcTo(6f, 6f, 0f, false, true, 166f, 112f)
                close()
                moveToRelative(-6f, 26f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(70f, -14f)
                arcToRelative(98.11f, 98.11f, 0f, false, true, -98f, 98f)
                horizontalLineTo(47.67f)
                arcTo(13.68f, 13.68f, 0f, false, true, 34f, 208.33f)
                verticalLineTo(124f)
                arcToRelative(98f, 98f, 0f, false, true, 196f, 0f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(86f, 86f, 0f, false, false, -172f, 0f)
                verticalLineToRelative(84.33f)
                arcTo(1.67f, 1.67f, 0f, false, false, 47.67f, 210f)
                horizontalLineTo(132f)
                arcTo(86.1f, 86.1f, 0f, false, false, 218f, 124f)
                close()
            }
        }.build()
        return _ChatTeardropText!!
    }

@Suppress("ObjectPropertyName")
private var _ChatTeardropText: ImageVector? = null
