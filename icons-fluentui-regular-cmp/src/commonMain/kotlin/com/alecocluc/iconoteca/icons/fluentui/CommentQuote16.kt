package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentQuote16: ImageVector
    get() {
        if (_CommentQuote16 != null) {
            return _CommentQuote16!!
        }
        _CommentQuote16 = ImageVector.Builder(
            name = "CommentQuote16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2.75f)
                arcTo(1.74f, 1.74f, 0f, false, false, 8.25f, 1f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -1.73f, 2f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 2.4f, 1.37f)
                arcToRelative(5.65f, 5.65f, 0f, false, true, -1.78f, 3.78f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.71f, 0.7f)
                curveToRelative(0.8f, -0.79f, 1.34f, -1.6f, 1.69f, -2.6f)
                curveToRelative(0.31f, -0.91f, 0.44f, -1.96f, 0.46f, -3.25f)
                verticalLineToRelative(-0.25f)
                close()
                moveToRelative(4.54f, 3.5f)
                arcToRelative(7.96f, 7.96f, 0f, false, false, 0.42f, -2.22f)
                curveToRelative(0.03f, -0.4f, 0.04f, -0.82f, 0.04f, -1.28f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, -1.08f, 1.62f)
                arcToRelative(5.65f, 5.65f, 0f, false, true, -1.78f, 3.78f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.71f, 0.7f)
                arcTo(7.4f, 7.4f, 0f, false, false, 14f, 7.41f)
                curveToRelative(0.22f, -0.36f, 0.4f, -0.74f, 0.54f, -1.15f)
                close()
                moveTo(15f, 7.69f)
                verticalLineTo(9.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(8.69f)
                lineToRelative(-3.06f, 2.68f)
                arcTo(0.98f, 0.98f, 0f, false, true, 4f, 13.94f)
                verticalLineTo(12f)
                horizontalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 9.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 2f)
                horizontalLineToRelative(2.1f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -0.09f, 1f)
                horizontalLineTo(3.5f)
                curveTo(2.67f, 3f, 2f, 3.67f, 2f, 4.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(5f)
                verticalLineToRelative(2.9f)
                lineTo(8.31f, 11f)
                horizontalLineToRelative(4.19f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-0.4f)
                curveToRelative(0.4f, -0.45f, 0.72f, -0.92f, 1f, -1.42f)
                close()
            }
        }.build()
        return _CommentQuote16!!
    }

@Suppress("ObjectPropertyName")
private var _CommentQuote16: ImageVector? = null
