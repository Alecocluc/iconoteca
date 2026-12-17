package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EmojiMultiple24: ImageVector
    get() {
        if (_EmojiMultiple24 != null) {
            return _EmojiMultiple24!!
        }
        _EmojiMultiple24 = ImageVector.Builder(
            name = "EmojiMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 8.5f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 4.94f, 6.31f)
                arcToRelative(8f, 8f, 0f, false, true, 1.72f, -4.8f)
                arcToRelative(2f, 2f, 0f, false, false, -1.68f, 0.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.14f, -0.97f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 4.02f, -0.95f)
                arcToRelative(8f, 8f, 0f, false, true, 4.95f, -1.84f)
                arcTo(6.5f, 6.5f, 0f, false, false, 2f, 8.5f)
                close()
                moveToRelative(5.5f, -2f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(4f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveTo(22f, 15f)
                arcToRelative(7f, 7f, 0f, true, true, -14f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                close()
                moveToRelative(-8.5f, -1.5f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveToRelative(4.47f, 3.22f)
                arcToRelative(0.63f, 0.63f, 0f, false, false, -0.88f, 0.07f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -4.18f, 0f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, -0.95f, 0.82f)
                arcToRelative(4f, 4f, 0f, false, false, 6.08f, -0.01f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, -0.07f, -0.88f)
                close()
                moveToRelative(-0.47f, -2.22f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _EmojiMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiMultiple24: ImageVector? = null
