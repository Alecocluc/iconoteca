package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EmojiSadSlight24: ImageVector
    get() {
        if (_EmojiSadSlight24 != null) {
            return _EmojiSadSlight24!!
        }
        _EmojiSadSlight24 = ImageVector.Builder(
            name = "EmojiSadSlight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 12f)
                arcToRelative(10f, 10f, 0f, true, false, -20f, 0f)
                arcToRelative(10f, 10f, 0f, false, false, 20f, 0f)
                close()
                moveTo(7.75f, 10f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.5f, 0f)
                close()
                moveToRelative(6f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.5f, 0f)
                close()
                moveToRelative(2f, 4f)
                horizontalLineToRelative(0.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-0.6f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, -3.47f, 1.28f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                arcTo(7.24f, 7.24f, 0f, false, true, 15.75f, 14f)
                close()
            }
        }.build()
        return _EmojiSadSlight24!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiSadSlight24: ImageVector? = null
