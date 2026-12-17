package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EmojiAdd16: ImageVector
    get() {
        if (_EmojiAdd16 != null) {
            return _EmojiAdd16!!
        }
        _EmojiAdd16 = ImageVector.Builder(
            name = "EmojiAdd16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 13f)
                horizontalLineToRelative(0.25f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.14f, -2.5f)
                arcTo(3.47f, 3.47f, 0f, false, true, 4.4f, 9.33f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.75f, -0.66f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.35f, 0.78f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 5.5f, -2.2f)
                lineTo(13f, 7f)
                arcToRelative(6f, 6f, 0f, true, false, -6f, 6f)
                close()
                moveTo(5.25f, 6.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
                moveToRelative(3.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
                moveTo(15f, 11.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
                moveToRelative(-3f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(11f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(11f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(12f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(12f)
                verticalLineTo(9.5f)
                close()
            }
        }.build()
        return _EmojiAdd16!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiAdd16: ImageVector? = null
