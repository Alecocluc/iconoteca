package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EmojiAdd16: ImageVector
    get() {
        if (_EmojiAdd16 != null) {
            return _EmojiAdd16!!
        }
        _EmojiAdd16 = ImageVector.Builder(
            name = "EmojiAdd16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 7f)
                arcToRelative(6f, 6f, 0f, true, false, -5.75f, 6f)
                arcToRelative(4.47f, 4.47f, 0f, false, true, -0.22f, -1f)
                horizontalLineTo(7f)
                arcToRelative(5f, 5f, 0f, true, true, 5f, -5f)
                verticalLineToRelative(0.03f)
                curveToRelative(0.34f, 0.04f, 0.68f, 0.11f, 1f, 0.22f)
                verticalLineTo(7f)
                close()
                moveToRelative(-5.89f, 3.5f)
                curveToRelative(0.09f, -0.37f, 0.21f, -0.72f, 0.38f, -1.05f)
                arcToRelative(2.51f, 2.51f, 0f, false, true, -2.35f, -0.78f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.75f, 0.66f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 2.72f, 1.17f)
                close()
                moveTo(6f, 6f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcTo(0.75f, 0.75f, 0f, false, true, 6f, 6f)
                close()
                moveToRelative(2.75f, 0.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveTo(15f, 11.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
                moveToRelative(-3f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(11f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(11f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(12f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(12f)
                verticalLineTo(9.5f)
                close()
            }
        }.build()
        return _EmojiAdd16!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiAdd16: ImageVector? = null
