package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EmojiMultiple20: ImageVector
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
                moveTo(7f, 2f)
                arcToRelative(5f, 5f, 0f, false, true, 4.9f, 4.03f)
                curveToRelative(-0.33f, 0.03f, -0.66f, 0.08f, -0.98f, 0.16f)
                arcToRelative(4f, 4f, 0f, true, false, -4.73f, 4.73f)
                curveToRelative(-0.08f, 0.32f, -0.13f, 0.65f, -0.16f, 0.99f)
                arcTo(5f, 5f, 0f, false, true, 7f, 2f)
                close()
                moveToRelative(0.7f, 6.12f)
                curveToRelative(0.24f, -0.26f, 0.5f, -0.5f, 0.78f, -0.73f)
                arcToRelative(3f, 3f, 0f, false, false, -3.76f, 0.66f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.76f, 0.65f)
                arcToRelative(2f, 2f, 0f, false, true, 2.21f, -0.58f)
                close()
                moveTo(6.24f, 5.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveToRelative(3f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveToRelative(1.25f, 6.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(4.6f, 1.82f)
                curveToRelative(0.21f, 0.18f, 0.24f, 0.5f, 0.06f, 0.7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -5.32f, 0.01f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.76f, -0.65f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 3.8f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.06f)
                close()
                moveToRelative(-0.6f, -1.82f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(-2f, 5.75f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, -11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, 11f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, 9f)
                close()
            }
        }.build()
        return _EmojiMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiMultiple20: ImageVector? = null
