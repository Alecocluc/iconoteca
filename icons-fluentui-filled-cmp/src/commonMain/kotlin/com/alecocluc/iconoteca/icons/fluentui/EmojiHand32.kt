package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EmojiHand32: ImageVector
    get() {
        if (_EmojiHand32 != null) {
            return _EmojiHand32!!
        }
        _EmojiHand32 = ImageVector.Builder(
            name = "EmojiHand32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(7.55f)
                arcToRelative(4.31f, 4.31f, 0f, false, true, 2.48f, -0.5f)
                curveToRelative(0.5f, 0.08f, 0.86f, 0.3f, 1.1f, 0.56f)
                arcToRelative(1.69f, 1.69f, 0f, false, true, 0.35f, 0.53f)
                lineToRelative(0.01f, 0.02f)
                verticalLineToRelative(0.02f)
                arcToRelative(1f, 1f, 0f, false, true, -0.44f, 1.19f)
                horizontalLineToRelative(-0.02f)
                lineToRelative(-0.06f, 0.04f)
                arcToRelative(9.68f, 9.68f, 0f, false, false, -1.18f, 0.82f)
                curveToRelative(-0.76f, 0.58f, -1.74f, 1.43f, -2.64f, 2.5f)
                curveToRelative(-0.37f, 0.45f, -0.8f, 0.85f, -1.27f, 1.2f)
                arcTo(4.46f, 4.46f, 0f, false, true, 9.53f, 19f)
                horizontalLineTo(8.26f)
                arcToRelative(4f, 4f, 0f, false, true, -3.43f, -1.94f)
                lineToRelative(-1.12f, -1.87f)
                arcTo(5f, 5f, 0f, false, true, 3f, 12.62f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(4f, 17.5f)
                verticalLineToRelative(-0.26f)
                arcToRelative(7.83f, 7.83f, 0f, false, false, 3.75f, -2.54f)
                arcToRelative(14.84f, 14.84f, 0f, false, true, 3.5f, -3.03f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0.83f, -3.56f)
                arcTo(9.5f, 9.5f, 0f, true, true, 11f, 20.5f)
                close()
                moveToRelative(5.37f, 2.05f)
                arcToRelative(1f, 1f, 0f, false, false, -0.15f, 1.4f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 8.56f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -1.56f, -1.25f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -5.44f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -0.15f)
                close()
                moveTo(19.25f, 19f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0f)
                close()
                moveTo(23f, 20.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
            }
        }.build()
        return _EmojiHand32!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiHand32: ImageVector? = null
