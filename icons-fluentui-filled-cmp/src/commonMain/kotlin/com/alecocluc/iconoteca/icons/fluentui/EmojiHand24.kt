package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EmojiHand24: ImageVector
    get() {
        if (_EmojiHand24 != null) {
            return _EmojiHand24!!
        }
        _EmojiHand24 = ImageVector.Builder(
            name = "EmojiHand24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 7.5f)
                verticalLineTo(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(5.81f)
                arcTo(4.4f, 4.4f, 0f, false, true, 13f, 8f)
                curveToRelative(0.5f, 0f, 0.93f, 0.12f, 1.24f, 0.28f)
                curveToRelative(0.16f, 0.08f, 0.3f, 0.17f, 0.42f, 0.28f)
                lineToRelative(0.19f, 0.21f)
                curveToRelative(0.05f, 0.07f, 0.15f, 0.24f, 0.15f, 0.48f)
                curveToRelative(0f, 0.26f, -0.13f, 0.5f, -0.35f, 0.64f)
                lineToRelative(-1.9f, 1.19f)
                lineToRelative(-1.67f, 1.89f)
                lineToRelative(-1.37f, 1.9f)
                arcTo(2.75f, 2.75f, 0f, false, true, 7.48f, 16f)
                horizontalLineTo(6.34f)
                curveToRelative(-0.93f, 0f, -1.82f, -0.47f, -2.3f, -1.31f)
                arcToRelative(20.7f, 20.7f, 0f, false, true, -0.98f, -1.9f)
                arcToRelative(5.58f, 5.58f, 0f, false, true, -0.56f, -2.04f)
                verticalLineToRelative(-7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                close()
                moveTo(15f, 22f)
                arcToRelative(7f, 7f, 0f, false, true, -6.73f, -5.08f)
                curveToRelative(0.9f, -0.2f, 1.7f, -0.71f, 2.25f, -1.47f)
                lineToRelative(1.35f, -1.86f)
                lineToRelative(1.53f, -1.74f)
                lineToRelative(1.78f, -1.12f)
                curveToRelative(0.5f, -0.32f, 0.82f, -0.88f, 0.82f, -1.48f)
                arcToRelative(1.86f, 1.86f, 0f, false, false, -0.47f, -1.23f)
                arcTo(7f, 7f, 0f, false, true, 15f, 22f)
                close()
                moveToRelative(3f, -8f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveToRelative(-5.86f, 2.71f)
                curveToRelative(-0.3f, 0.29f, -0.31f, 0.76f, -0.02f, 1.06f)
                arcToRelative(3.99f, 3.99f, 0f, false, false, 5.76f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.08f, -1.04f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -3.6f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -0.02f)
                close()
                moveTo(14f, 14f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
            }
        }.build()
        return _EmojiHand24!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiHand24: ImageVector? = null
