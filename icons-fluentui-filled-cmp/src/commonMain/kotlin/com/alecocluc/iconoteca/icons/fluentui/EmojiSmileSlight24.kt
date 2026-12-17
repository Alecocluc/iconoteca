package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EmojiSmileSlight24: ImageVector
    get() {
        if (_EmojiSmileSlight24 != null) {
            return _EmojiSmileSlight24!!
        }
        _EmojiSmileSlight24 = ImageVector.Builder(
            name = "EmojiSmileSlight24",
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
                moveToRelative(-3.61f, 5.1f)
                curveToRelative(0.48f, 0.3f, 1.15f, 0.46f, 1.86f, 0.46f)
                curveToRelative(0.7f, 0f, 1.38f, -0.16f, 1.86f, -0.45f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0.78f, 1.28f)
                arcToRelative(5.2f, 5.2f, 0f, false, true, -2.64f, 0.67f)
                arcToRelative(5.2f, 5.2f, 0f, false, true, -2.64f, -0.67f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0.78f, -1.28f)
                close()
            }
        }.build()
        return _EmojiSmileSlight24!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiSmileSlight24: ImageVector? = null
