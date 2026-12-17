package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EmojiEdit48: ImageVector
    get() {
        if (_EmojiEdit48 != null) {
            return _EmojiEdit48!!
        }
        _EmojiEdit48 = ImageVector.Builder(
            name = "EmojiEdit48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 22f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
                moveTo(33f, 19.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveTo(18.45f, 34.68f)
                curveToRelative(1.71f, 0.9f, 3.62f, 1.34f, 5.55f, 1.32f)
                curveToRelative(0.62f, 0f, 1.24f, -0.03f, 1.85f, -0.12f)
                lineTo(32.62f, 29f)
                arcToRelative(1.24f, 1.24f, 0f, false, false, -0.93f, 0.6f)
                arcTo(9.21f, 9.21f, 0f, false, true, 24f, 33.5f)
                arcToRelative(9.22f, 9.22f, 0f, false, true, -7.69f, -3.9f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.13f, 1.3f)
                curveToRelative(1.1f, 1.6f, 2.56f, 2.9f, 4.27f, 3.78f)
                close()
                moveTo(6.5f, 24f)
                arcToRelative(17.5f, 17.5f, 0f, false, false, 16.03f, 17.44f)
                lineToRelative(-0.4f, 1.56f)
                curveToRelative(-0.08f, 0.3f, -0.12f, 0.6f, -0.13f, 0.9f)
                arcToRelative(20f, 20f, 0f, true, true, 21.93f, -21.59f)
                arcToRelative(6f, 6f, 0f, false, false, -2.54f, -0.28f)
                arcTo(17.5f, 17.5f, 0f, false, false, 6.5f, 24f)
                close()
                moveToRelative(38.33f, 1.17f)
                arcToRelative(3.98f, 3.98f, 0f, false, false, -5.65f, 0.02f)
                lineToRelative(-13.5f, 13.72f)
                arcToRelative(3f, 3f, 0f, false, false, -0.78f, 1.35f)
                lineToRelative(-0.83f, 3.24f)
                arcToRelative(2f, 2f, 0f, false, false, 2.43f, 2.44f)
                lineToRelative(3.24f, -0.84f)
                arcToRelative(3f, 3f, 0f, false, false, 1.35f, -0.77f)
                lineTo(44.8f, 30.82f)
                arcToRelative(3.98f, 3.98f, 0f, false, false, 0.02f, -5.65f)
                close()
            }
        }.build()
        return _EmojiEdit48!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiEdit48: ImageVector? = null
