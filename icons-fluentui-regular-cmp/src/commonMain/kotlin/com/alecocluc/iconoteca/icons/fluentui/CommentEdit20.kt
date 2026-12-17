package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentEdit20: ImageVector
    get() {
        if (_CommentEdit20 != null) {
            return _CommentEdit20!!
        }
        _CommentEdit20 = ImageVector.Builder(
            name = "CommentEdit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 8.13f)
                verticalLineTo(5.57f)
                curveTo(17f, 4.7f, 16.3f, 4f, 15.4f, 4f)
                horizontalLineTo(4.6f)
                curveTo(3.7f, 4f, 3f, 4.71f, 3f, 5.57f)
                verticalLineToRelative(6.7f)
                curveToRelative(0f, 0.86f, 0.7f, 1.57f, 1.6f, 1.57f)
                horizontalLineToRelative(1.6f)
                verticalLineTo(17f)
                lineToRelative(2.17f, -1.6f)
                lineToRelative(-0.31f, 1.25f)
                lineToRelative(-0.05f, 0.26f)
                lineToRelative(-1.21f, 0.9f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -0.2f)
                arcToRelative(0.98f, 0.98f, 0f, false, true, -0.2f, -0.6f)
                verticalLineToRelative(-2.17f)
                horizontalLineToRelative(-0.6f)
                arcTo(2.58f, 2.58f, 0f, false, true, 2f, 12.28f)
                verticalLineTo(5.57f)
                arcTo(2.58f, 2.58f, 0f, false, true, 4.6f, 3f)
                horizontalLineToRelative(10.8f)
                curveTo(16.84f, 3f, 18f, 4.15f, 18f, 5.57f)
                verticalLineToRelative(3.12f)
                curveToRelative(-0.3f, -0.26f, -0.64f, -0.44f, -1f, -0.56f)
                close()
                moveToRelative(-2.2f, 1.42f)
                lineToRelative(-4.82f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, -0.58f, 1.02f)
                lineToRelative(-0.37f, 1.5f)
                arcToRelative(0.89f, 0.89f, 0f, false, false, 1.07f, 1.07f)
                lineToRelative(1.5f, -0.37f)
                curveToRelative(0.39f, -0.1f, 0.74f, -0.3f, 1.02f, -0.58f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(1.87f, 1.87f, 0f, true, false, -2.64f, -2.64f)
                close()
            }
        }.build()
        return _CommentEdit20!!
    }

@Suppress("ObjectPropertyName")
private var _CommentEdit20: ImageVector? = null
