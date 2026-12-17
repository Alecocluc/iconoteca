package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommentMultipleCheckmark16: ImageVector
    get() {
        if (_CommentMultipleCheckmark16 != null) {
            return _CommentMultipleCheckmark16!!
        }
        _CommentMultipleCheckmark16 = ImageVector.Builder(
            name = "CommentMultipleCheckmark16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(4.59f, 14.8f)
                lineToRelative(1.79f, -1.3f)
                arcTo(5.49f, 5.49f, 0f, false, true, 11.5f, 6f)
                curveToRelative(0.52f, 0f, 1.02f, 0.07f, 1.5f, 0.2f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1.59f, 0.8f)
                close()
                moveTo(14f, 6f)
                verticalLineToRelative(0.6f)
                curveToRelative(0.36f, 0.18f, 0.7f, 0.4f, 1f, 0.66f)
                verticalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -1.73f, 1f)
                horizontalLineTo(11f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, 3f, 3f)
                close()
                moveToRelative(2f, 5.5f)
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
        return _CommentMultipleCheckmark16!!
    }

@Suppress("ObjectPropertyName")
private var _CommentMultipleCheckmark16: ImageVector? = null
