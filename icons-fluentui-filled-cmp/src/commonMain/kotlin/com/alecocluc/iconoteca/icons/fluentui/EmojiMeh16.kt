package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EmojiMeh16: ImageVector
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
                moveTo(2f, 8f)
                arcToRelative(6f, 6f, 0f, true, false, 12f, 0f)
                arcTo(6f, 6f, 0f, false, false, 2f, 8f)
                close()
                moveToRelative(5f, -1f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcTo(0.75f, 0.75f, 0f, false, true, 7f, 7f)
                close()
                moveToRelative(3.5f, 0f)
                arcTo(0.75f, 0.75f, 0f, true, true, 9f, 7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(6f, 9f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
            }
        }.build()
        return _EmojiMeh16!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiMeh16: ImageVector? = null
