package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EmojiSad20: ImageVector
    get() {
        if (_EmojiSad20 != null) {
            return _EmojiSad20!!
        }
        _EmojiSad20 = ImageVector.Builder(
            name = "EmojiSad20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 9.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(6f, -1f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(0.06f, 4.89f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.07f)
                arcTo(4.3f, 4.3f, 0f, false, false, 10f, 12.25f)
                curveToRelative(-1.02f, -0.01f, -1.75f, 0.27f, -2.21f, 0.55f)
                arcToRelative(3.09f, 3.09f, 0f, false, false, -0.65f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.78f, -0.62f)
                lineToRelative(0.39f, 0.31f)
                lineToRelative(-0.39f, -0.31f)
                verticalLineToRelative(-0.01f)
                lineToRelative(0.02f, -0.02f)
                arcToRelative(2.07f, 2.07f, 0f, false, true, 0.23f, -0.23f)
                curveToRelative(0.15f, -0.13f, 0.37f, -0.31f, 0.67f, -0.49f)
                curveToRelative(0.6f, -0.35f, 1.5f, -0.69f, 2.72f, -0.69f)
                arcToRelative(5.3f, 5.3f, 0f, false, true, 2.72f, 0.7f)
                arcToRelative(4.06f, 4.06f, 0f, false, true, 0.9f, 0.71f)
                lineToRelative(0.01f, 0.02f)
                horizontalLineToRelative(0.01f)
                lineToRelative(-0.39f, 0.32f)
                lineToRelative(0.39f, -0.31f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.08f, 0.7f)
                close()
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(-7f, 8f)
                arcToRelative(7f, 7f, 0f, true, true, 14f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, -14f, 0f)
                close()
            }
        }.build()
        return _EmojiSad20!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiSad20: ImageVector? = null
