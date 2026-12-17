package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentText20: ImageVector
    get() {
        if (_CommentText20 != null) {
            return _CommentText20!!
        }
        _CommentText20 = ImageVector.Builder(
            name = "CommentText20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.4f, 13.84f)
                horizontalLineToRelative(-4.92f)
                lineTo(6.21f, 17f)
                horizontalLineTo(6.2f)
                verticalLineToRelative(-3.16f)
                horizontalLineTo(4.6f)
                curveToRelative(-0.9f, 0f, -1.6f, -0.71f, -1.6f, -1.56f)
                verticalLineTo(5.57f)
                curveTo(3f, 4.7f, 3.7f, 4f, 4.6f, 4f)
                horizontalLineToRelative(10.8f)
                curveToRelative(0.9f, 0f, 1.6f, 0.71f, 1.6f, 1.57f)
                verticalLineToRelative(6.7f)
                curveToRelative(0f, 0.86f, -0.7f, 1.57f, -1.6f, 1.57f)
                close()
                moveToRelative(-10f, 3.76f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0.2f)
                lineToRelative(4.01f, -2.96f)
                horizontalLineToRelative(4.59f)
                curveToRelative(1.44f, 0f, 2.6f, -1.15f, 2.6f, -2.56f)
                verticalLineTo(5.57f)
                arcTo(2.58f, 2.58f, 0f, false, false, 15.4f, 3f)
                horizontalLineTo(4.6f)
                arcTo(2.58f, 2.58f, 0f, false, false, 2f, 5.57f)
                verticalLineToRelative(6.7f)
                arcToRelative(2.58f, 2.58f, 0f, false, false, 2.6f, 2.57f)
                horizontalLineToRelative(0.6f)
                verticalLineToRelative(2.17f)
                curveToRelative(0f, 0.22f, 0.07f, 0.42f, 0.2f, 0.6f)
                close()
                moveTo(9.5f, 10f)
                horizontalLineTo(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveToRelative(-2f, -1f)
                horizontalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveTo(5f, 11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(5f)
                close()
                moveToRelative(7.5f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _CommentText20!!
    }

@Suppress("ObjectPropertyName")
private var _CommentText20: ImageVector? = null
