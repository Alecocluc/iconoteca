package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentMultiple32: ImageVector
    get() {
        if (_CommentMultiple32 != null) {
            return _CommentMultiple32!!
        }
        _CommentMultiple32 = ImageVector.Builder(
            name = "CommentMultiple32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(27.5f, 17.01f)
                verticalLineToRelative(3.74f)
                curveToRelative(1.2f, -0.81f, 2f, -2.19f, 2f, -3.75f)
                verticalLineToRelative(-5.5f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(11f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -3.75f, 2f)
                horizontalLineTo(21.5f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 6f)
                verticalLineToRelative(5.51f)
                close()
                moveTo(7.5f, 7f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 11.5f)
                verticalLineToRelative(9f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 25f)
                horizontalLineTo(8f)
                verticalLineToRelative(3.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.4f, 1.2f)
                lineToRelative(6.21f, -4.7f)
                horizontalLineToRelative(4.89f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-9f)
                arcTo(4.5f, 4.5f, 0f, false, false, 21.5f, 7f)
                horizontalLineToRelative(-14f)
                close()
                moveTo(5f, 11.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 9f)
                horizontalLineToRelative(14f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-5.56f)
                lineTo(10f, 27.49f)
                verticalLineTo(23f)
                horizontalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5f, 20.5f)
                verticalLineToRelative(-9f)
                close()
            }
        }.build()
        return _CommentMultiple32!!
    }

@Suppress("ObjectPropertyName")
private var _CommentMultiple32: ImageVector? = null
