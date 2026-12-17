package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ChatTeardropText: ImageVector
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
                moveTo(172f, 108f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(64f)
                arcTo(12f, 12f, 0f, false, true, 172f, 108f)
                close()
                moveToRelative(-12f, 28f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(76f, -12f)
                arcTo(104.11f, 104.11f, 0f, false, true, 132f, 228f)
                horizontalLineTo(47.67f)
                arcTo(19.69f, 19.69f, 0f, false, true, 28f, 208.33f)
                verticalLineTo(124f)
                arcToRelative(104f, 104f, 0f, false, true, 208f, 0f)
                close()
                moveToRelative(-24f, 0f)
                arcToRelative(80f, 80f, 0f, false, false, -160f, 0f)
                verticalLineToRelative(80f)
                horizontalLineToRelative(80f)
                arcTo(80.09f, 80.09f, 0f, false, false, 212f, 124f)
                close()
            }
        }.build()
        return _ChatTeardropText!!
    }

@Suppress("ObjectPropertyName")
private var _ChatTeardropText: ImageVector? = null
