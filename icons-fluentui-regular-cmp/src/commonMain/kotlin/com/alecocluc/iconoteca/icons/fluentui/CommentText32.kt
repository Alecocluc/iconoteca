package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentText32: ImageVector
    get() {
        if (_CommentText32 != null) {
            return _CommentText32!!
        }
        _CommentText32 = ImageVector.Builder(
            name = "CommentText32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 7.5f)
                verticalLineToRelative(12f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 24f)
                horizontalLineTo(8f)
                verticalLineToRelative(4.08f)
                arcToRelative(2f, 2f, 0f, false, false, 3.3f, 1.52f)
                lineToRelative(6.57f, -5.6f)
                horizontalLineToRelative(7.63f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-12f)
                arcTo(4.5f, 4.5f, 0f, false, false, 25.5f, 3f)
                horizontalLineToRelative(-19f)
                close()
                moveTo(4f, 7.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 5f)
                horizontalLineToRelative(19f)
                arcTo(2.5f, 2.5f, 0f, false, true, 28f, 7.5f)
                verticalLineToRelative(12f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-8f)
                arcToRelative(1f, 1f, 0f, false, false, -0.65f, 0.24f)
                lineTo(10f, 28.08f)
                verticalLineTo(23f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 19.5f)
                verticalLineToRelative(-12f)
                close()
                moveTo(15f, 15f)
                horizontalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                close()
                moveToRelative(-4f, -2f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                close()
                moveToRelative(-3f, 4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(8f)
                close()
                moveToRelative(13f, 2f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _CommentText32!!
    }

@Suppress("ObjectPropertyName")
private var _CommentText32: ImageVector? = null
