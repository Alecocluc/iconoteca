package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EmojiSadSlight20: ImageVector
    get() {
        if (_EmojiSadSlight20 != null) {
            return _EmojiSadSlight20!!
        }
        _EmojiSadSlight20 = ImageVector.Builder(
            name = "EmojiSadSlight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(8.5f, 8.5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(4f, -1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveToRelative(0.3f, 4.5f)
                horizontalLineToRelative(0.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.8f)
                curveToRelative(-1.07f, 0f, -2.13f, 0.32f, -3.02f, 0.92f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.56f, -0.84f)
                arcTo(6.45f, 6.45f, 0f, false, true, 12.8f, 12f)
                close()
            }
        }.build()
        return _EmojiSadSlight20!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiSadSlight20: ImageVector? = null
