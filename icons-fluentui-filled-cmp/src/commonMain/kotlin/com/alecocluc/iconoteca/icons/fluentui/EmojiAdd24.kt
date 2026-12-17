package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EmojiAdd24: ImageVector
    get() {
        if (_EmojiAdd24 != null) {
            return _EmojiAdd24!!
        }
        _EmojiAdd24 = ImageVector.Builder(
            name = "EmojiAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, false, true, 9.97f, 10.78f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -10.88f, 3.63f)
                arcToRelative(4.49f, 4.49f, 0f, false, true, -2.63f, -1.63f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.18f, 0.93f)
                arcToRelative(6f, 6f, 0f, false, false, 3.73f, 2.21f)
                curveToRelative(0.1f, 1.56f, 0.76f, 2.98f, 1.77f, 4.05f)
                lineTo(12f, 22f)
                arcToRelative(10f, 10f, 0f, true, true, 0f, -20f)
                close()
                moveToRelative(5.5f, 12f)
                horizontalLineToRelative(-0.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.4f)
                lineToRelative(-0.01f, 0.1f)
                verticalLineTo(17f)
                horizontalLineToRelative(-2.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.4f)
                verticalLineToRelative(0.19f)
                curveToRelative(0.04f, 0.2f, 0.2f, 0.36f, 0.4f, 0.4f)
                horizontalLineTo(17f)
                verticalLineToRelative(2.61f)
                curveToRelative(0.05f, 0.2f, 0.2f, 0.36f, 0.41f, 0.4f)
                horizontalLineToRelative(0.18f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.4f, -0.4f)
                lineToRelative(0.01f, -0.1f)
                verticalLineTo(18f)
                horizontalLineToRelative(2.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.4f, -0.41f)
                verticalLineToRelative(-0.18f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, -0.4f)
                lineToRelative(-0.1f, -0.01f)
                horizontalLineTo(18f)
                verticalLineToRelative(-2.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.41f, -0.4f)
                horizontalLineToRelative(-0.09f)
                close()
                moveTo(9f, 8.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                close()
                moveToRelative(6f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                close()
            }
        }.build()
        return _EmojiAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiAdd24: ImageVector? = null
