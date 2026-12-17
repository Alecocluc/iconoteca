package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentBadge32: ImageVector
    get() {
        if (_CommentBadge32 != null) {
            return _CommentBadge32!!
        }
        _CommentBadge32 = ImageVector.Builder(
            name = "CommentBadge32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.17f, 3f)
                curveToRelative(-0.35f, 0.6f, -0.57f, 1.28f, -0.65f, 2f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 7.5f)
                verticalLineToRelative(12f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 22f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(5.08f)
                lineToRelative(6.85f, -5.84f)
                arcToRelative(1f, 1f, 0f, false, true, 0.65f, -0.24f)
                horizontalLineToRelative(8f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-9.03f)
                curveToRelative(0.72f, -0.07f, 1.4f, -0.3f, 2f, -0.64f)
                verticalLineToRelative(9.67f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-7.63f)
                lineToRelative(-6.57f, 5.6f)
                arcTo(2f, 2f, 0f, false, true, 8f, 28.08f)
                verticalLineTo(24f)
                horizontalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 19.5f)
                verticalLineToRelative(-12f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 3f)
                horizontalLineToRelative(16.67f)
                close()
                moveToRelative(4.33f, -1f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, -7f)
                close()
            }
        }.build()
        return _CommentBadge32!!
    }

@Suppress("ObjectPropertyName")
private var _CommentBadge32: ImageVector? = null
