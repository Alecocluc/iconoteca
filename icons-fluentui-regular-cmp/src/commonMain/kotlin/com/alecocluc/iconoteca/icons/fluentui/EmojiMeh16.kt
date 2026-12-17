package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EmojiMeh16: ImageVector
    get() {
        if (_EmojiMeh16 != null) {
            return _EmojiMeh16!!
        }
        _EmojiMeh16 = ImageVector.Builder(
            name = "EmojiMeh16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 7f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcTo(0.75f, 0.75f, 0f, false, true, 7f, 7f)
                close()
                moveToRelative(2.75f, 0.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveTo(6f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6f)
                close()
                moveToRelative(2f, -7f)
                arcToRelative(6f, 6f, 0f, true, true, 0f, 12f)
                arcTo(6f, 6f, 0f, false, true, 8f, 2f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, 10f)
                arcTo(5f, 5f, 0f, false, false, 8f, 3f)
                close()
            }
        }.build()
        return _EmojiMeh16!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiMeh16: ImageVector? = null
