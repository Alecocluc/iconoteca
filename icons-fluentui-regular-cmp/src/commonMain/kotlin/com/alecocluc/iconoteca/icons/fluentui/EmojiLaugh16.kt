package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EmojiLaugh16: ImageVector
    get() {
        if (_EmojiLaugh16 != null) {
            return _EmojiLaugh16!!
        }
        _EmojiLaugh16 = ImageVector.Builder(
            name = "EmojiLaugh16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                arcTo(0.5f, 0.5f, 0f, false, false, 6f, 6f)
                close()
                moveToRelative(4f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                arcTo(0.5f, 0.5f, 0f, false, false, 10f, 6f)
                close()
                moveTo(4.54f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.57f)
                arcToRelative(4f, 4f, 0f, false, false, 7.92f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.57f)
                horizontalLineTo(4.54f)
                close()
                moveTo(8f, 11f)
                arcToRelative(3f, 3f, 0f, false, true, -2.83f, -2f)
                horizontalLineToRelative(5.66f)
                arcTo(3f, 3f, 0f, false, true, 8f, 11f)
                close()
                moveToRelative(6f, -3f)
                arcTo(6f, 6f, 0f, true, false, 2f, 8f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                close()
                moveTo(3f, 8f)
                arcToRelative(5f, 5f, 0f, true, true, 10f, 0f)
                arcTo(5f, 5f, 0f, false, true, 3f, 8f)
                close()
            }
        }.build()
        return _EmojiLaugh16!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiLaugh16: ImageVector? = null
