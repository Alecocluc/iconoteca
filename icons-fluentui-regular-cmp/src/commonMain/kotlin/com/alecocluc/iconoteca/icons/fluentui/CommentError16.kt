package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentError16: ImageVector
    get() {
        if (_CommentError16 != null) {
            return _CommentError16!!
        }
        _CommentError16 = ImageVector.Builder(
            name = "CommentError16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.6f, 3f)
                horizontalLineTo(3.5f)
                curveTo(2.67f, 3f, 2f, 3.67f, 2f, 4.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(5f)
                verticalLineToRelative(2.9f)
                lineTo(8.31f, 11f)
                horizontalLineToRelative(4.19f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.48f, -1.24f)
                curveToRelative(0.39f, -0.32f, 0.73f, -0.69f, 1.02f, -1.1f)
                verticalLineToRelative(0.84f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(8.69f)
                lineToRelative(-3.06f, 2.68f)
                arcTo(0.98f, 0.98f, 0f, false, true, 4f, 13.94f)
                verticalLineTo(12f)
                horizontalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 9.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 2f)
                horizontalLineToRelative(2.76f)
                curveToRelative(-0.26f, 0.3f, -0.48f, 0.64f, -0.66f, 1f)
                close()
                moveToRelative(4.9f, 7f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveTo(10f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(1.13f, 4f)
                arcToRelative(0.62f, 0.62f, 0f, true, true, -1.25f, 0f)
                arcToRelative(0.62f, 0.62f, 0f, false, true, 1.24f, 0f)
                close()
            }
        }.build()
        return _CommentError16!!
    }

@Suppress("ObjectPropertyName")
private var _CommentError16: ImageVector? = null
