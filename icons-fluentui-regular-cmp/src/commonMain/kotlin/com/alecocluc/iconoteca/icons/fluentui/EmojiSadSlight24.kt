package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EmojiSadSlight24: ImageVector
    get() {
        if (_EmojiSadSlight24 != null) {
            return _EmojiSadSlight24!!
        }
        _EmojiSadSlight24 = ImageVector.Builder(
            name = "EmojiSadSlight24",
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
                moveToRelative(-0.5f, 4f)
                arcToRelative(7.24f, 7.24f, 0f, false, false, -4.53f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                curveToRelative(0.27f, -0.28f, 0.8f, -0.6f, 1.47f, -0.86f)
                arcToRelative(5.75f, 5.75f, 0f, false, true, 2f, -0.42f)
                horizontalLineToRelative(0.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-0.6f)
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
        return _EmojiSadSlight24!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiSadSlight24: ImageVector? = null
