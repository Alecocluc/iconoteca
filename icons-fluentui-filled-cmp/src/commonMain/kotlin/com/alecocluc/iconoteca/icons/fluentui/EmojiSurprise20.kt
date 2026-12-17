package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EmojiSurprise20: ImageVector
    get() {
        if (_EmojiSurprise20 != null) {
            return _EmojiSurprise20!!
        }
        _EmojiSurprise20 = ImageVector.Builder(
            name = "EmojiSurprise20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 10f)
                arcToRelative(8f, 8f, 0f, true, true, 16f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(5.5f, -0.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(4.25f, 3f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, -3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 3.5f, 0f)
                close()
                moveToRelative(0.75f, -3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _EmojiSurprise20!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiSurprise20: ImageVector? = null
