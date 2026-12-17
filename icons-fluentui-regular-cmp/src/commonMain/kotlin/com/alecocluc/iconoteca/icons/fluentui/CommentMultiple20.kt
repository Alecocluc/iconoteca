package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentMultiple20: ImageVector
    get() {
        if (_CommentMultiple20 != null) {
            return _CommentMultiple20!!
        }
        _CommentMultiple20 = ImageVector.Builder(
            name = "CommentMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.39f, 4.11f)
                arcTo(3.5f, 3.5f, 0f, false, true, 17f, 7.5f)
                verticalLineToRelative(6f)
                curveToRelative(0.6f, -0.46f, 1f, -1.18f, 1f, -2f)
                verticalLineToRelative(-4f)
                arcTo(4.5f, 4.5f, 0f, false, false, 13.5f, 3f)
                horizontalLineToRelative(-7f)
                curveToRelative(-0.82f, 0f, -1.54f, 0.4f, -2f, 1f)
                horizontalLineToRelative(9f)
                arcToRelative(3.54f, 3.54f, 0f, false, true, 0.89f, 0.11f)
                close()
                moveTo(4.5f, 5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 7.5f)
                verticalLineToRelative(6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 16f)
                horizontalLineTo(5f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1.59f, 0.8f)
                lineTo(9.06f, 16f)
                horizontalLineToRelative(4.44f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 13.5f, 5f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(3f, 7.5f)
                curveTo(3f, 6.67f, 3.67f, 6f, 4.5f, 6f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(8.73f)
                lineTo(6f, 17f)
                verticalLineToRelative(-2f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 13.5f)
                verticalLineToRelative(-6f)
                close()
            }
        }.build()
        return _CommentMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _CommentMultiple20: ImageVector? = null
