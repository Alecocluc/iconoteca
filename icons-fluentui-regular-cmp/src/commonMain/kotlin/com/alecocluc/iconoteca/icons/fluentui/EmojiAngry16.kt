package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EmojiAngry16: ImageVector
    get() {
        if (_EmojiAngry16 != null) {
            return _EmojiAngry16!!
        }
        _EmojiAngry16 = ImageVector.Builder(
            name = "EmojiAngry16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 7f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.26f, -0.55f)
                lineToRelative(-0.6f, -0.6f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.71f, -0.7f)
                lineToRelative(1f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.1f, 0.57f)
                curveToRelative(0.03f, 0.09f, 0.05f, 0.18f, 0.05f, 0.28f)
                close()
                moveToRelative(2.75f, 0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.5f, -1.3f)
                lineToRelative(0.6f, -0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.1f, 0.57f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.7f, 1.03f)
                close()
                moveToRelative(-4.32f, 3.62f)
                curveToRelative(0.2f, 0.19f, 0.52f, 0.17f, 0.7f, -0.04f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.73f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.75f, -0.66f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -5.22f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.04f, 0.7f)
                close()
                moveTo(8f, 2f)
                arcToRelative(6f, 6f, 0f, true, true, 0f, 12f)
                arcTo(6f, 6f, 0f, false, true, 8f, 2f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, 10f)
                arcTo(5f, 5f, 0f, false, false, 8f, 3f)
                close()
            }
        }.build()
        return _EmojiAngry16!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiAngry16: ImageVector? = null
