package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ChatTeardrop: ImageVector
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
                moveTo(132f, 20f)
                arcTo(104.11f, 104.11f, 0f, false, false, 28f, 124f)
                verticalLineToRelative(84.33f)
                arcTo(19.69f, 19.69f, 0f, false, false, 47.67f, 228f)
                horizontalLineTo(132f)
                arcToRelative(104f, 104f, 0f, false, false, 0f, -208f)
                close()
                moveToRelative(0f, 184f)
                horizontalLineTo(52f)
                verticalLineTo(124f)
                arcToRelative(80f, 80f, 0f, true, true, 80f, 80f)
                close()
            }
        }.build()
        return _ChatTeardrop!!
    }

@Suppress("ObjectPropertyName")
private var _ChatTeardrop: ImageVector? = null
