package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EmojiMeme20: ImageVector
    get() {
        if (_EmojiMeme20 != null) {
            return _EmojiMeme20!!
        }
        _EmojiMeme20 = ImageVector.Builder(
            name = "EmojiMeme20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(7.99f, 7.99f, 0f, false, true, 6.25f, 3f)
                horizontalLineTo(3.75f)
                arcTo(7.99f, 7.99f, 0f, false, true, 10f, 2f)
                close()
                moveToRelative(7f, 9f)
                horizontalLineToRelative(0.94f)
                arcTo(8f, 8f, 0f, false, true, 2f, 10f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-1f)
                close()
                moveTo(6.19f, 13.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.08f, 0.7f)
                arcToRelative(5f, 5f, 0f, false, false, 7.78f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.78f, -0.63f)
                arcToRelative(4f, 4f, 0f, false, true, -6.22f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.07f)
                close()
                moveTo(18f, 6f)
                horizontalLineTo(3f)
                verticalLineToRelative(1f)
                horizontalLineTo(2f)
                verticalLineToRelative(1f)
                horizontalLineTo(1f)
                verticalLineToRelative(1f)
                horizontalLineTo(0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1f)
                verticalLineTo(9f)
                horizontalLineToRelative(1f)
                verticalLineTo(8f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(1f)
                verticalLineTo(8f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(1f)
                verticalLineTo(8f)
                horizontalLineToRelative(1f)
                verticalLineTo(6f)
                close()
                moveTo(6f, 8f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                horizontalLineTo(6f)
                verticalLineTo(9f)
                horizontalLineTo(5f)
                verticalLineTo(8f)
                horizontalLineToRelative(1f)
                close()
                moveToRelative(7f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-1f)
                verticalLineTo(9f)
                horizontalLineToRelative(-1f)
                verticalLineTo(8f)
                horizontalLineToRelative(1f)
                close()
            }
        }.build()
        return _EmojiMeme20!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiMeme20: ImageVector? = null
