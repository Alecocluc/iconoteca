package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EmojiLaugh20: ImageVector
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
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(6.5f, 8.08f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, -0.16f)
                curveToRelative(0.13f, -0.83f, 0.9f, -1.42f, 1.75f, -1.42f)
                reflectiveCurveToRelative(1.61f, 0.59f, 1.74f, 1.42f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.99f, 0.16f)
                curveToRelative(-0.04f, -0.3f, -0.34f, -0.58f, -0.75f, -0.58f)
                curveToRelative(-0.42f, 0f, -0.71f, 0.28f, -0.76f, 0.58f)
                close()
                moveToRelative(5.5f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, -0.16f)
                curveToRelative(0.13f, -0.83f, 0.9f, -1.42f, 1.75f, -1.42f)
                reflectiveCurveToRelative(1.61f, 0.59f, 1.74f, 1.42f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.99f, 0.16f)
                curveToRelative(-0.04f, -0.3f, -0.34f, -0.58f, -0.75f, -0.58f)
                curveToRelative(-0.42f, 0f, -0.71f, 0.28f, -0.76f, 0.58f)
                close()
                moveTo(5.5f, 10.5f)
                horizontalLineToRelative(9f)
                curveToRelative(-0.22f, 2.2f, -1.93f, 4f, -4.5f, 4f)
                arcToRelative(4.36f, 4.36f, 0f, false, true, -4.5f, -4f)
                close()
            }
        }.build()
        return _EmojiLaugh20!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiLaugh20: ImageVector? = null
