package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ChatTeardrop: ImageVector
    get() {
        if (_ChatTeardrop != null) {
            return _ChatTeardrop!!
        }
        _ChatTeardrop = ImageVector.Builder(
            name = "ChatTeardrop",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 124f)
                arcTo(100.11f, 100.11f, 0f, false, true, 132f, 224f)
                horizontalLineTo(47.67f)
                arcTo(15.69f, 15.69f, 0f, false, true, 32f, 208.33f)
                verticalLineTo(124f)
                arcToRelative(100f, 100f, 0f, false, true, 200f, 0f)
                close()
            }
        }.build()
        return _ChatTeardrop!!
    }

@Suppress("ObjectPropertyName")
private var _ChatTeardrop: ImageVector? = null
