package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommentMultiple16: ImageVector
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
                moveTo(14f, 10.73f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(3.27f)
                arcTo(2f, 2f, 0f, false, true, 5f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, false, true, -1f, 1.73f)
                close()
                moveTo(1f, 6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(7.07f)
                lineTo(4.6f, 14.8f)
                arcTo(1f, 1f, 0f, false, true, 3f, 14f)
                verticalLineToRelative(-1f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _CommentMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _CommentMultiple16: ImageVector? = null
