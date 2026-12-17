package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EmojiSmileSlight24: ImageVector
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
                moveTo(10.25f, 10f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0f)
                close()
                moveToRelative(6f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0f)
                close()
                moveToRelative(-6.11f, 5.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.78f, 1.3f)
                arcToRelative(5.2f, 5.2f, 0f, false, false, 2.64f, 0.66f)
                curveToRelative(0.92f, 0f, 1.87f, -0.2f, 2.64f, -0.67f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.78f, -1.28f)
                curveToRelative(-0.48f, 0.29f, -1.15f, 0.45f, -1.86f, 0.45f)
                curveToRelative(-0.7f, 0f, -1.38f, -0.16f, -1.86f, -0.45f)
                close()
                moveTo(22f, 12f)
                arcToRelative(10f, 10f, 0f, true, false, -20f, 0f)
                arcToRelative(10f, 10f, 0f, false, false, 20f, 0f)
                close()
                moveTo(3.5f, 12f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, 17f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, -17f, 0f)
                close()
            }
        }.build()
        return _EmojiSmileSlight24!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiSmileSlight24: ImageVector? = null
