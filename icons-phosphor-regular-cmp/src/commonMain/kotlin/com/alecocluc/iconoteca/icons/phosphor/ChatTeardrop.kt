package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ChatTeardrop: ImageVector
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
                moveTo(132f, 24f)
                arcTo(100.11f, 100.11f, 0f, false, false, 32f, 124f)
                verticalLineToRelative(84.33f)
                arcTo(15.69f, 15.69f, 0f, false, false, 47.67f, 224f)
                horizontalLineTo(132f)
                arcToRelative(100f, 100f, 0f, false, false, 0f, -200f)
                close()
                moveToRelative(0f, 184f)
                horizontalLineTo(48f)
                verticalLineTo(124f)
                arcToRelative(84f, 84f, 0f, true, true, 84f, 84f)
                close()
            }
        }.build()
        return _ChatTeardrop!!
    }

@Suppress("ObjectPropertyName")
private var _ChatTeardrop: ImageVector? = null
