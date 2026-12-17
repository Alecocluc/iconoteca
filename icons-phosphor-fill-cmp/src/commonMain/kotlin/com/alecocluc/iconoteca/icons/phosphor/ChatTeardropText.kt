package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ChatTeardropText: ImageVector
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
                moveTo(132f, 24f)
                arcTo(100.11f, 100.11f, 0f, false, false, 32f, 124f)
                verticalLineToRelative(84.33f)
                arcTo(15.69f, 15.69f, 0f, false, false, 47.67f, 224f)
                horizontalLineTo(132f)
                arcToRelative(100f, 100f, 0f, false, false, 0f, -200f)
                close()
                moveToRelative(28f, 128f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveToRelative(0f, -32f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
            }
        }.build()
        return _ChatTeardropText!!
    }

@Suppress("ObjectPropertyName")
private var _ChatTeardropText: ImageVector? = null
