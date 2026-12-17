package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EmojiLaugh20: ImageVector
    get() {
        if (_EmojiLaugh20 != null) {
            return _EmojiLaugh20!!
        }
        _EmojiLaugh20 = ImageVector.Builder(
            name = "EmojiLaugh20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 8.08f)
                curveToRelative(0.04f, -0.3f, 0.33f, -0.58f, 0.75f, -0.58f)
                curveToRelative(0.41f, 0f, 0.7f, 0.28f, 0.75f, 0.58f)
                arcTo(0.5f, 0.5f, 0f, true, false, 9f, 7.92f)
                arcTo(1.73f, 1.73f, 0f, false, false, 7.25f, 6.5f)
                curveToRelative(-0.86f, 0f, -1.62f, 0.59f, -1.74f, 1.42f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.98f, 0.16f)
                close()
                moveToRelative(6.25f, -0.58f)
                curveToRelative(-0.42f, 0f, -0.71f, 0.28f, -0.76f, 0.58f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.98f, -0.16f)
                curveToRelative(0.12f, -0.83f, 0.88f, -1.42f, 1.74f, -1.42f)
                curveToRelative(0.85f, 0f, 1.61f, 0.59f, 1.74f, 1.42f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.99f, 0.16f)
                curveToRelative(-0.04f, -0.3f, -0.34f, -0.58f, -0.75f, -0.58f)
                close()
                moveTo(5.5f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.55f)
                arcTo(4.86f, 4.86f, 0f, false, false, 10f, 15f)
                curveToRelative(2.84f, 0f, 4.75f, -2f, 5f, -4.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.55f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(4.5f, 4f)
                arcToRelative(3.85f, 3.85f, 0f, false, true, -3.92f, -3f)
                horizontalLineToRelative(7.83f)
                curveToRelative(-0.4f, 1.7f, -1.83f, 3f, -3.91f, 3f)
                close()
                moveToRelative(0f, -12f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(-7f, 8f)
                arcToRelative(7f, 7f, 0f, true, true, 14f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, -14f, 0f)
                close()
            }
        }.build()
        return _EmojiLaugh20!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiLaugh20: ImageVector? = null
