package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EmojiMeme16: ImageVector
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
                moveTo(8f, 14f)
                arcToRelative(6f, 6f, 0f, false, true, -5.92f, -5f)
                horizontalLineTo(3f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(5f)
                verticalLineTo(9f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(4.66f)
                arcTo(6f, 6f, 0f, false, true, 8f, 14f)
                close()
                moveTo(8f, 2f)
                curveToRelative(-1.78f, 0f, -3.37f, 0.77f, -4.47f, 2f)
                horizontalLineToRelative(8.94f)
                curveTo(11.37f, 2.77f, 9.77f, 2f, 8f, 2f)
                close()
                moveToRelative(-1.88f, 8.66f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.74f, 0.68f)
                arcToRelative(3.54f, 3.54f, 0f, false, false, 5.24f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.74f, -0.68f)
                arcToRelative(2.54f, 2.54f, 0f, false, true, -3.76f, 0f)
                close()
                moveTo(15f, 5f)
                horizontalLineTo(2f)
                verticalLineToRelative(1f)
                horizontalLineTo(1f)
                verticalLineToRelative(1f)
                horizontalLineTo(0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(3f)
                verticalLineTo(8f)
                horizontalLineToRelative(1f)
                verticalLineTo(7f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(3f)
                verticalLineTo(8f)
                horizontalLineToRelative(1f)
                verticalLineTo(7f)
                horizontalLineToRelative(1f)
                verticalLineTo(5f)
                close()
                moveTo(4f, 6f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                close()
                moveToRelative(1f, 2f)
                verticalLineTo(7f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                horizontalLineTo(5f)
                close()
                moveToRelative(6f, -2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-1f)
                verticalLineTo(7f)
                horizontalLineToRelative(-1f)
                verticalLineTo(6f)
                horizontalLineToRelative(1f)
                close()
            }
        }.build()
        return _EmojiMeme16!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiMeme16: ImageVector? = null
