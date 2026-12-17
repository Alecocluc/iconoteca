package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentQuote20: ImageVector
    get() {
        if (_CommentQuote20 != null) {
            return _CommentQuote20!!
        }
        _CommentQuote20 = ImageVector.Builder(
            name = "CommentQuote20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 4f)
                arcToRelative(2f, 2f, 0f, true, false, -1.14f, 1.8f)
                arcToRelative(7.67f, 7.67f, 0f, false, true, -0.5f, 1.78f)
                curveToRelative(-0.42f, 0.96f, -1f, 1.76f, -1.73f, 2.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.74f, 0.66f)
                arcToRelative(10.5f, 10.5f, 0f, false, false, 1.9f, -2.85f)
                arcTo(9.9f, 9.9f, 0f, false, false, 13f, 4f)
                close()
                moveToRelative(5f, 4.79f)
                verticalLineToRelative(3.49f)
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
                horizontalLineToRelative(3.57f)
                arcTo(3f, 3f, 0f, false, false, 8f, 4f)
                horizontalLineTo(4.6f)
                curveTo(3.7f, 4f, 3f, 4.71f, 3f, 5.57f)
                verticalLineToRelative(6.7f)
                curveToRelative(0f, 0.86f, 0.7f, 1.57f, 1.6f, 1.57f)
                horizontalLineToRelative(1.6f)
                verticalLineTo(17f)
                lineToRelative(4.28f, -3.16f)
                horizontalLineToRelative(4.92f)
                curveToRelative(0.9f, 0f, 1.6f, -0.71f, 1.6f, -1.56f)
                verticalLineToRelative(-1.86f)
                curveToRelative(0.37f, -0.5f, 0.71f, -1.04f, 1f, -1.63f)
                close()
                moveTo(16f, 2f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                arcToRelative(9.9f, 9.9f, 0f, false, true, -0.73f, 3.98f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, -1.9f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.74f, -0.66f)
                arcToRelative(9.52f, 9.52f, 0f, false, false, 1.72f, -2.59f)
                curveToRelative(0.23f, -0.52f, 0.4f, -1.1f, 0.51f, -1.78f)
                arcTo(2f, 2f, 0f, true, true, 16f, 2f)
                close()
            }
        }.build()
        return _CommentQuote20!!
    }

@Suppress("ObjectPropertyName")
private var _CommentQuote20: ImageVector? = null
