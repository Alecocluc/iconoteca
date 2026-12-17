package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommentMultipleCheckmark20: ImageVector
    get() {
        if (_CommentMultipleCheckmark20 != null) {
            return _CommentMultipleCheckmark20!!
        }
        _CommentMultipleCheckmark20 = ImageVector.Builder(
            name = "CommentMultipleCheckmark20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 7.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 13.5f, 4f)
                horizontalLineToRelative(-9f)
                curveToRelative(0.46f, -0.6f, 1.18f, -1f, 2f, -1f)
                horizontalLineToRelative(7f)
                arcTo(4.5f, 4.5f, 0f, false, true, 18f, 7.5f)
                verticalLineToRelative(2.76f)
                curveToRelative(-0.3f, -0.26f, -0.64f, -0.48f, -1f, -0.66f)
                verticalLineTo(7.5f)
                close()
                moveTo(9.06f, 16f)
                horizontalLineToRelative(0.15f)
                arcTo(5.5f, 5.5f, 0f, false, true, 16f, 9.2f)
                verticalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 13.5f, 5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 7.5f)
                verticalLineToRelative(6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 16f)
                horizontalLineTo(5f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1.59f, 0.8f)
                lineTo(9.06f, 16f)
                close()
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.15f, -1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-2.65f, 2.64f)
                lineToRelative(-0.65f, -0.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1f, 1f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _CommentMultipleCheckmark20!!
    }

@Suppress("ObjectPropertyName")
private var _CommentMultipleCheckmark20: ImageVector? = null
