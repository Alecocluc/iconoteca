package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EmojiEdit20: ImageVector
    get() {
        if (_EmojiEdit20 != null) {
            return _EmojiEdit20!!
        }
        _EmojiEdit20 = ImageVector.Builder(
            name = "EmojiEdit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 10f)
                arcToRelative(8f, 8f, 0f, false, false, 7f, 7.94f)
                curveToRelative(0.02f, -0.1f, 0.03f, -0.2f, 0.06f, -0.29f)
                lineToRelative(0.17f, -0.7f)
                arcToRelative(7f, 7f, 0f, true, true, 7.7f, -7.94f)
                curveToRelative(0.34f, -0.03f, 0.69f, 0.01f, 1.02f, 0.1f)
                arcTo(8f, 8f, 0f, false, false, 2f, 10f)
                close()
                moveToRelative(8.27f, 4.67f)
                lineToRelative(0.82f, -0.82f)
                arcToRelative(4f, 4f, 0f, false, true, -4.2f, -1.34f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.78f, 0.63f)
                arcTo(5f, 5f, 0f, false, false, 10f, 15f)
                curveToRelative(0.08f, -0.12f, 0.18f, -0.23f, 0.28f, -0.33f)
                close()
                moveTo(13.5f, 8.5f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveToRelative(-5f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveToRelative(2.48f, 6.88f)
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
        return _EmojiEdit20!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiEdit20: ImageVector? = null
