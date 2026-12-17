package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EmojiSad16: ImageVector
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
                moveTo(14f, 8f)
                arcTo(6f, 6f, 0f, true, false, 2f, 8f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                close()
                moveTo(3f, 8f)
                arcToRelative(5f, 5f, 0f, true, true, 10f, 0f)
                arcTo(5f, 5f, 0f, false, true, 3f, 8f)
                close()
                moveToRelative(4f, -1.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveToRelative(3.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveToRelative(-4.37f, 4.07f)
                arcToRelative(2.53f, 2.53f, 0f, false, true, 3.74f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.76f, -0.64f)
                arcToRelative(3.53f, 3.53f, 0f, false, false, -5.26f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.76f, 0.64f)
                close()
            }
        }.build()
        return _EmojiSad16!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiSad16: ImageVector? = null
