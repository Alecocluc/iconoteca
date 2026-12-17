package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentError20: ImageVector
    get() {
        if (_CommentError20 != null) {
            return _CommentError20!!
        }
        _CommentError20 = ImageVector.Builder(
            name = "CommentError20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveTo(14.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(0f, 5.13f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, 0f, -1.25f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, 0f, 1.25f)
                close()
                moveTo(17f, 10.4f)
                verticalLineToRelative(1.88f)
                curveToRelative(0f, 0.85f, -0.7f, 1.56f, -1.6f, 1.56f)
                horizontalLineToRelative(-4.92f)
                lineTo(6.21f, 17f)
                horizontalLineTo(6.2f)
                verticalLineToRelative(-3.16f)
                horizontalLineTo(4.6f)
                curveToRelative(-0.9f, 0f, -1.6f, -0.71f, -1.6f, -1.56f)
                verticalLineTo(5.57f)
                curveTo(3f, 4.7f, 3.7f, 4f, 4.6f, 4f)
                horizontalLineToRelative(4.6f)
                curveToRelative(0.1f, -0.35f, 0.24f, -0.68f, 0.4f, -1f)
                horizontalLineToRelative(-5f)
                arcTo(2.58f, 2.58f, 0f, false, false, 2f, 5.57f)
                verticalLineToRelative(6.7f)
                arcToRelative(2.58f, 2.58f, 0f, false, false, 2.6f, 2.57f)
                horizontalLineToRelative(0.6f)
                verticalLineToRelative(2.17f)
                curveToRelative(0f, 0.22f, 0.07f, 0.42f, 0.2f, 0.6f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0.2f)
                lineToRelative(4.01f, -2.97f)
                horizontalLineToRelative(4.59f)
                curveToRelative(1.44f, 0f, 2.6f, -1.15f, 2.6f, -2.56f)
                verticalLineTo(9.74f)
                curveToRelative(-0.3f, 0.26f, -0.64f, 0.48f, -1f, 0.66f)
                close()
            }
        }.build()
        return _CommentError20!!
    }

@Suppress("ObjectPropertyName")
private var _CommentError20: ImageVector? = null
