package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EmojiAngry16: ImageVector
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
                moveTo(8f, 2f)
                arcToRelative(6f, 6f, 0f, true, true, 0f, 12f)
                arcTo(6f, 6f, 0f, false, true, 8f, 2f)
                close()
                moveTo(5.85f, 5.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(0.6f, 0.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.5f, 1.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.7f, -1.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.1f, -0.57f)
                lineToRelative(-1f, -1f)
                close()
                moveTo(10.5f, 7f)
                curveToRelative(0f, -0.22f, -0.1f, -0.41f, -0.24f, -0.55f)
                lineToRelative(0.6f, -0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.71f, -0.7f)
                lineToRelative(-1f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.1f, 0.57f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.7f, 1.03f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                close()
                moveToRelative(-4.36f, 4.33f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.72f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.75f, -0.66f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -5.22f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.75f, 0.66f)
                close()
            }
        }.build()
        return _EmojiAngry16!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiAngry16: ImageVector? = null
