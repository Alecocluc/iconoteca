package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EmojiMeme16: ImageVector
    get() {
        if (_EmojiMeme16 != null) {
            return _EmojiMeme16!!
        }
        _EmojiMeme16 = ImageVector.Builder(
            name = "EmojiMeme16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.77f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.37f, 0.17f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 3.72f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.04f)
                curveToRelative(0.22f, 0.18f, 0.23f, 0.5f, 0.05f, 0.7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -5.22f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.37f, -0.83f)
                close()
                moveTo(11f, 4f)
                arcToRelative(4.98f, 4.98f, 0f, false, false, -6f, 0f)
                horizontalLineTo(3.53f)
                arcToRelative(5.99f, 5.99f, 0f, false, true, 8.94f, 0f)
                horizontalLineTo(11f)
                close()
                moveToRelative(1.58f, 6f)
                arcTo(5f, 5f, 0f, false, true, 3.1f, 9f)
                horizontalLineTo(2.08f)
                arcToRelative(6f, 6f, 0f, false, false, 11.58f, 1f)
                horizontalLineToRelative(-1.08f)
                close()
                moveTo(0f, 7f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2f)
                horizontalLineTo(0f)
                verticalLineTo(7f)
                close()
                moveToRelative(2f, -2f)
                horizontalLineToRelative(13f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-3f)
                verticalLineTo(8f)
                horizontalLineTo(9f)
                verticalLineTo(7f)
                horizontalLineTo(8f)
                verticalLineToRelative(1f)
                horizontalLineTo(7f)
                verticalLineToRelative(1f)
                horizontalLineTo(4f)
                verticalLineTo(8f)
                horizontalLineTo(3f)
                verticalLineTo(7f)
                horizontalLineTo(1f)
                verticalLineTo(6f)
                horizontalLineToRelative(1f)
                verticalLineTo(5f)
                close()
                moveToRelative(3f, 1f)
                horizontalLineTo(4f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                verticalLineTo(7f)
                horizontalLineTo(5f)
                verticalLineTo(6f)
                close()
                moveToRelative(5f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                verticalLineTo(6f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(1f, 1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                verticalLineTo(7f)
                horizontalLineToRelative(-1f)
                close()
            }
        }.build()
        return _EmojiMeme16!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiMeme16: ImageVector? = null
