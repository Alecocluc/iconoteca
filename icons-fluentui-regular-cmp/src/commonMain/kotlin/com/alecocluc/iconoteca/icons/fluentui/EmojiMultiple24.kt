package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EmojiMultiple24: ImageVector
    get() {
        if (_EmojiMultiple24 != null) {
            return _EmojiMultiple24!!
        }
        _EmojiMultiple24 = ImageVector.Builder(
            name = "EmojiMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 2f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 6.31f, 4.94f)
                curveToRelative(-0.51f, 0.01f, -1.02f, 0.07f, -1.5f, 0.17f)
                arcToRelative(5f, 5f, 0f, true, false, -6.2f, 6.2f)
                curveToRelative(-0.1f, 0.48f, -0.16f, 0.99f, -0.17f, 1.5f)
                arcTo(6.5f, 6.5f, 0f, false, true, 8.5f, 2f)
                close()
                moveToRelative(0.16f, 8f)
                curveToRelative(0.36f, -0.45f, 0.76f, -0.86f, 1.2f, -1.22f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -4.02f, 0.95f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.14f, 0.97f)
                arcToRelative(2f, 2f, 0f, false, true, 1.68f, -0.7f)
                close()
                moveTo(7.5f, 6.5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(4f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(1f, 8f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(5.46f, 2.04f)
                curveToRelative(0.31f, 0.27f, 0.35f, 0.74f, 0.08f, 1.06f)
                arcToRelative(4f, 4f, 0f, false, true, -6.08f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.14f, -0.97f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 3.8f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -0.09f)
                close()
                moveToRelative(-0.46f, -2.04f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveTo(15f, 22f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, -14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, 14f)
                close()
                moveToRelative(0f, -1.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, -11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, 11f)
                close()
            }
        }.build()
        return _EmojiMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiMultiple24: ImageVector? = null
