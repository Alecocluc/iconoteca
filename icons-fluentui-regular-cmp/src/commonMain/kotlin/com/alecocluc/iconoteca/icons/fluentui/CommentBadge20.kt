package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentBadge20: ImageVector
    get() {
        if (_CommentBadge20 != null) {
            return _CommentBadge20!!
        }
        _CommentBadge20 = ImageVector.Builder(
            name = "CommentBadge20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 6f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(3f, 3f, 0f, false, false, 1f, -0.17f)
                verticalLineToRelative(5.45f)
                arcToRelative(2.58f, 2.58f, 0f, false, true, -2.6f, 2.56f)
                horizontalLineToRelative(-4.59f)
                lineTo(6.8f, 17.8f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -0.2f)
                arcToRelative(0.98f, 0.98f, 0f, false, true, -0.2f, -0.59f)
                verticalLineToRelative(-2.17f)
                horizontalLineToRelative(-0.6f)
                arcTo(2.58f, 2.58f, 0f, false, true, 2f, 12.28f)
                verticalLineTo(5.57f)
                arcTo(2.58f, 2.58f, 0f, false, true, 4.6f, 3f)
                horizontalLineToRelative(9.57f)
                arcTo(3f, 3f, 0f, false, false, 14f, 4f)
                horizontalLineTo(4.6f)
                curveTo(3.7f, 4f, 3f, 4.71f, 3f, 5.57f)
                verticalLineToRelative(6.7f)
                curveToRelative(0f, 0.86f, 0.7f, 1.57f, 1.6f, 1.57f)
                horizontalLineToRelative(1.6f)
                verticalLineTo(17f)
                lineToRelative(4.28f, -3.16f)
                horizontalLineToRelative(4.92f)
                curveToRelative(0.9f, 0f, 1.6f, -0.71f, 1.6f, -1.56f)
                verticalLineTo(7f)
                close()
            }
        }.build()
        return _CommentBadge20!!
    }

@Suppress("ObjectPropertyName")
private var _CommentBadge20: ImageVector? = null
