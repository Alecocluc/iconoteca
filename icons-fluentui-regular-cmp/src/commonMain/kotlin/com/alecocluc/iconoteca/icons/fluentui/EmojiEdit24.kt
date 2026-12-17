package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EmojiEdit24: ImageVector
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
                arcToRelative(3.3f, 3.3f, 0f, false, false, -1.53f, -0.24f)
                arcToRelative(8.5f, 8.5f, 0f, true, false, -9.14f, 9.46f)
                lineToRelative(-0.24f, 0.94f)
                curveToRelative(-0.04f, 0.18f, -0.06f, 0.36f, -0.06f, 0.54f)
                arcTo(10f, 10f, 0f, false, true, 12f, 2f)
                close()
                moveToRelative(0f, 14.5f)
                curveToRelative(1.12f, 0f, 2.17f, -0.41f, 2.98f, -1.13f)
                lineToRelative(-2.49f, 2.5f)
                lineToRelative(-0.12f, 0.12f)
                arcToRelative(6f, 6f, 0f, false, true, -5.09f, -2.28f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.18f, -0.93f)
                arcTo(4.5f, 4.5f, 0f, false, false, 12f, 16.5f)
                close()
                moveTo(9f, 8.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
                moveToRelative(6f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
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
