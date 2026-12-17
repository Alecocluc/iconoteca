package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentMultiple16: ImageVector
    get() {
        if (_CommentMultiple16 != null) {
            return _CommentMultiple16!!
        }
        _CommentMultiple16 = ImageVector.Builder(
            name = "CommentMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 9f)
                verticalLineToRelative(1.73f)
                arcTo(2f, 2f, 0f, false, false, 15f, 9f)
                verticalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -1.73f, 1f)
                horizontalLineTo(11f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(3f)
                close()
                moveTo(3f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1.59f, 0.8f)
                lineTo(7.07f, 13f)
                horizontalLineTo(11f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(3f)
                close()
                moveTo(2f, 6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(6.75f)
                lineTo(4f, 14f)
                verticalLineToRelative(-2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _CommentMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _CommentMultiple16: ImageVector? = null
