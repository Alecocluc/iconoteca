package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EmojiEdit16: ImageVector
    get() {
        if (_EmojiEdit16 != null) {
            return _EmojiEdit16!!
        }
        _EmojiEdit16 = ImageVector.Builder(
            name = "EmojiEdit16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 7.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(-0.11f, 1.92f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.75f, 0.66f)
                curveToRelative(0.2f, 0.22f, 0.42f, 0.42f, 0.67f, 0.58f)
                lineToRelative(0.21f, -0.24f)
                lineToRelative(0.5f, -0.5f)
                curveToRelative(-0.24f, -0.13f, -0.45f, -0.3f, -0.63f, -0.5f)
                close()
                moveTo(3f, 8f)
                arcToRelative(5f, 5f, 0f, false, false, 2.4f, 4.27f)
                lineToRelative(-0.25f, 1.01f)
                arcTo(6f, 6f, 0f, true, true, 13.2f, 5f)
                curveToRelative(-0.36f, 0f, -0.73f, 0.05f, -1.07f, 0.18f)
                arcTo(5f, 5f, 0f, false, false, 3f, 8f)
                close()
                moveToRelative(6.75f, -1.75f)
                curveToRelative(0.26f, 0f, 0.48f, 0.13f, 0.62f, 0.32f)
                lineTo(9.32f, 7.62f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.43f, -1.37f)
                close()
                moveToRelative(-2.77f, 5.13f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(1.87f, 1.87f, 0f, true, true, 2.64f, 2.64f)
                lineToRelative(-4.83f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -1.02f, 0.58f)
                lineToRelative(-1.5f, 0.37f)
                arcToRelative(0.89f, 0.89f, 0f, false, true, -1.07f, -1.07f)
                lineToRelative(0.37f, -1.5f)
                curveToRelative(0.1f, -0.39f, 0.3f, -0.74f, 0.58f, -1.02f)
                close()
            }
        }.build()
        return _EmojiEdit16!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiEdit16: ImageVector? = null
