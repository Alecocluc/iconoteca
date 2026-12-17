package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EmojiSadSlight20: ImageVector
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
                moveTo(8.5f, 8.5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(4f, 1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(0.3f, 2.5f)
                curveToRelative(-1.27f, 0f, -2.52f, 0.38f, -3.58f, 1.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.56f, 0.84f)
                curveToRelative(0.9f, -0.6f, 1.95f, -0.92f, 3.02f, -0.92f)
                horizontalLineToRelative(0.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.8f)
                close()
                moveTo(2f, 10f)
                arcToRelative(8f, 8f, 0f, true, true, 16f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(8f, -7f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, -14f)
                close()
            }
        }.build()
        return _EmojiSadSlight20!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiSadSlight20: ImageVector? = null
