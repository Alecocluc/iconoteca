package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EmojiAdd20: ImageVector
    get() {
        if (_EmojiAdd20 != null) {
            return _EmojiAdd20!!
        }
        _EmojiAdd20 = ImageVector.Builder(
            name = "EmojiAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 9f)
                arcToRelative(8f, 8f, 0f, true, false, -7.41f, 7.98f)
                arcTo(5.46f, 5.46f, 0f, false, true, 9.2f, 16f)
                horizontalLineTo(9f)
                arcToRelative(7f, 7f, 0f, true, true, 7f, -6.8f)
                curveToRelative(0.34f, 0.1f, 0.67f, 0.23f, 0.98f, 0.39f)
                lineTo(17f, 9f)
                close()
                moveToRelative(-7.98f, 5f)
                curveToRelative(0.03f, -0.34f, 0.1f, -0.68f, 0.19f, -1f)
                horizontalLineTo(9f)
                arcToRelative(4f, 4f, 0f, false, true, -3.11f, -1.49f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.78f, 0.63f)
                arcTo(5f, 5f, 0f, false, false, 9f, 14f)
                horizontalLineToRelative(0.02f)
                close()
                moveToRelative(3.48f, -6.5f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveToRelative(-5f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveToRelative(11.5f, 7f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(14f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(15f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _EmojiAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiAdd20: ImageVector? = null
