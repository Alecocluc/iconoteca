package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EmojiMeme24: ImageVector
    get() {
        if (_EmojiMeme24 != null) {
            return _EmojiMeme24!!
        }
        _EmojiMeme24 = ImageVector.Builder(
            name = "EmojiMeme24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 6f)
                horizontalLineToRelative(-1.98f)
                arcTo(8.48f, 8.48f, 0f, false, false, 5.98f, 6f)
                horizontalLineTo(4f)
                arcToRelative(9.99f, 9.99f, 0f, false, true, 16f, 0f)
                close()
                moveTo(3.5f, 12f)
                curveToRelative(0f, -0.34f, 0.02f, -0.67f, 0.06f, -1f)
                horizontalLineTo(2.05f)
                arcToRelative(10f, 10f, 0f, true, false, 19.9f, 2f)
                horizontalLineTo(21f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-0.73f)
                arcTo(8.5f, 8.5f, 0f, false, true, 3.5f, 12f)
                close()
                moveToRelative(8.5f, 4.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -3.54f, -1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.17f, 0.93f)
                arcToRelative(6f, 6f, 0f, false, false, 9.42f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.17f, -0.92f)
                arcTo(4.5f, 4.5f, 0f, false, true, 12f, 16.5f)
                close()
                moveTo(3f, 7f)
                horizontalLineToRelative(19f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(1f)
                horizontalLineTo(6f)
                verticalLineToRelative(-1f)
                horizontalLineTo(5f)
                verticalLineToRelative(-2f)
                horizontalLineTo(4f)
                verticalLineTo(9f)
                horizontalLineTo(2f)
                verticalLineTo(8f)
                horizontalLineToRelative(1f)
                verticalLineTo(7f)
                close()
                moveToRelative(-2f, 3f)
                verticalLineTo(9f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                horizontalLineTo(1f)
                close()
                moveToRelative(0f, 0f)
                horizontalLineTo(0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(6f, -1f)
                horizontalLineTo(6f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-1f)
                horizontalLineTo(7f)
                verticalLineTo(9f)
                close()
                moveToRelative(9f, 0f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-1f)
                verticalLineTo(9f)
                close()
            }
        }.build()
        return _EmojiMeme24!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiMeme24: ImageVector? = null
