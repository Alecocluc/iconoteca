package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EmojiEdit28: ImageVector
    get() {
        if (_EmojiEdit28 != null) {
            return _EmojiEdit28!!
        }
        _EmojiEdit28 = ImageVector.Builder(
            name = "EmojiEdit28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 14f)
                arcToRelative(12f, 12f, 0f, false, true, 23.98f, -0.75f)
                arcToRelative(3.29f, 3.29f, 0f, false, false, -3.59f, 0.71f)
                lineToRelative(-3.04f, 3.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.72f, 0.32f)
                arcToRelative(2.22f, 2.22f, 0f, false, true, -0.25f, 0.3f)
                arcTo(5.92f, 5.92f, 0f, false, true, 14f, 19.5f)
                arcToRelative(5.92f, 5.92f, 0f, false, true, -4.62f, -2.16f)
                lineToRelative(-0.01f, -0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.24f, 0.84f)
                lineToRelative(0.01f, 0.02f)
                arcToRelative(3.06f, 3.06f, 0f, false, false, 0.1f, 0.13f)
                lineToRelative(0.28f, 0.33f)
                arcToRelative(7.42f, 7.42f, 0f, false, false, 6.98f, 2.21f)
                lineToRelative(-1.01f, 1f)
                curveToRelative(-0.47f, 0.48f, -0.8f, 1.07f, -0.97f, 1.72f)
                lineToRelative(-0.46f, 1.83f)
                curveToRelative(-0.04f, 0.18f, -0.06f, 0.37f, -0.06f, 0.55f)
                arcTo(12f, 12f, 0f, false, true, 2f, 14f)
                close()
                moveToRelative(15.5f, -1f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveTo(12f, 11.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                close()
                moveToRelative(11.1f, 3.17f)
                lineToRelative(-7.9f, 7.9f)
                curveToRelative(-0.35f, 0.35f, -0.6f, 0.78f, -0.7f, 1.25f)
                lineToRelative(-0.47f, 1.83f)
                curveToRelative(-0.2f, 0.8f, 0.53f, 1.52f, 1.32f, 1.32f)
                lineToRelative(1.83f, -0.46f)
                curveToRelative(0.47f, -0.12f, 0.9f, -0.36f, 1.25f, -0.7f)
                lineToRelative(7.9f, -7.9f)
                arcToRelative(2.29f, 2.29f, 0f, false, false, -3.23f, -3.24f)
                close()
            }
        }.build()
        return _EmojiEdit28!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiEdit28: ImageVector? = null
