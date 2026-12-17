package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EmojiEdit16: ImageVector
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
                moveTo(8f, 2f)
                arcToRelative(6f, 6f, 0f, false, true, 5.2f, 3f)
                arcToRelative(2.86f, 2.86f, 0f, false, false, -2.1f, 0.84f)
                lineToRelative(-0.73f, 0.73f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.05f, 1.05f)
                lineToRelative(-2.55f, 2.56f)
                curveToRelative(-0.24f, -0.14f, -0.45f, -0.31f, -0.63f, -0.51f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.75f, 0.66f)
                curveToRelative(0.2f, 0.22f, 0.42f, 0.42f, 0.67f, 0.58f)
                curveToRelative(-0.3f, 0.36f, -0.51f, 0.79f, -0.63f, 1.25f)
                lineToRelative(-0.28f, 1.12f)
                arcTo(6f, 6f, 0f, false, true, 8f, 2f)
                close()
                moveTo(6.25f, 7.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(0.73f, 3.63f)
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
