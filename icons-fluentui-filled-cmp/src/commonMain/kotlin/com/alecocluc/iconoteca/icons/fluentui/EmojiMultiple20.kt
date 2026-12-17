package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EmojiMultiple20: ImageVector
    get() {
        if (_EmojiMultiple20 != null) {
            return _EmojiMultiple20!!
        }
        _EmojiMultiple20 = ImageVector.Builder(
            name = "EmojiMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 7f)
                arcToRelative(5f, 5f, 0f, false, false, 4.03f, 4.9f)
                arcToRelative(6.48f, 6.48f, 0f, false, true, 1.66f, -3.78f)
                arcToRelative(2f, 2f, 0f, false, false, -2.21f, 0.58f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.76f, -0.65f)
                arcToRelative(3f, 3f, 0f, false, true, 3.76f, -0.66f)
                arcToRelative(6.47f, 6.47f, 0f, false, true, 3.43f, -1.36f)
                arcTo(5f, 5f, 0f, false, false, 2f, 7f)
                close()
                moveToRelative(4.25f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveToRelative(3f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveToRelative(8.75f, 7f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-6.75f, -1f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                close()
                moveToRelative(3.86f, 2.57f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.71f, 0.05f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -3.8f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.76f, 0.66f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 5.32f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.05f, -0.71f)
                close()
                moveToRelative(-0.61f, -1.82f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
            }
        }.build()
        return _EmojiMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiMultiple20: ImageVector? = null
