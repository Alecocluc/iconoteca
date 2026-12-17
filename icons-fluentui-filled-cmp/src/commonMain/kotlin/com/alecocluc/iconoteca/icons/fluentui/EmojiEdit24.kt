package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EmojiEdit24: ImageVector
    get() {
        if (_EmojiEdit24 != null) {
            return _EmojiEdit24!!
        }
        _EmojiEdit24 = ImageVector.Builder(
            name = "EmojiEdit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, false, true, 9.97f, 9.25f)
                arcToRelative(3.29f, 3.29f, 0f, false, false, -3.58f, 0.71f)
                lineToRelative(-2.63f, 2.64f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.23f, 0.19f)
                lineToRelative(-0.16f, 0.2f)
                lineToRelative(-0.39f, 0.38f)
                arcToRelative(4.49f, 4.49f, 0f, false, true, -6.52f, -0.59f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.18f, 0.93f)
                arcTo(6f, 6f, 0f, false, false, 12.37f, 18f)
                curveToRelative(-0.4f, 0.45f, -0.7f, 1f, -0.85f, 1.59f)
                lineToRelative(-0.46f, 1.83f)
                curveToRelative(-0.04f, 0.18f, -0.06f, 0.36f, -0.06f, 0.54f)
                arcTo(10f, 10f, 0f, false, true, 12f, 2f)
                close()
                moveTo(9f, 8.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                close()
                moveToRelative(6f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                close()
                moveToRelative(4.1f, 3.92f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.35f, 0.35f, -0.6f, 0.78f, -0.7f, 1.25f)
                lineToRelative(-0.47f, 1.83f)
                curveToRelative(-0.2f, 0.8f, 0.53f, 1.52f, 1.32f, 1.32f)
                lineToRelative(1.83f, -0.46f)
                curveToRelative(0.47f, -0.12f, 0.9f, -0.36f, 1.25f, -0.7f)
                lineToRelative(5.9f, -5.9f)
                arcToRelative(2.29f, 2.29f, 0f, false, false, -3.23f, -3.24f)
                close()
            }
        }.build()
        return _EmojiEdit24!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiEdit24: ImageVector? = null
