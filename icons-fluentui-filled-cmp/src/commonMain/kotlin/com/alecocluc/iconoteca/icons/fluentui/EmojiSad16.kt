package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EmojiSad16: ImageVector
    get() {
        if (_EmojiSad16 != null) {
            return _EmojiSad16!!
        }
        _EmojiSad16 = ImageVector.Builder(
            name = "EmojiSad16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 2f)
                arcToRelative(6f, 6f, 0f, true, true, 0f, 12f)
                arcTo(6f, 6f, 0f, false, true, 8f, 2f)
                close()
                moveTo(6.25f, 7.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(3.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(0.12f, 3.32f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.76f, -0.64f)
                arcToRelative(3.53f, 3.53f, 0f, false, false, -5.26f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.76f, 0.64f)
                arcToRelative(2.53f, 2.53f, 0f, false, true, 3.74f, 0f)
                close()
            }
        }.build()
        return _EmojiSad16!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiSad16: ImageVector? = null
