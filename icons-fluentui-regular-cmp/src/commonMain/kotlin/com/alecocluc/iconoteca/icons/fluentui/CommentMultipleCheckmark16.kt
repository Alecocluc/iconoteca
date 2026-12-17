package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentMultipleCheckmark16: ImageVector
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
                moveTo(15f, 7.26f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1f, -0.66f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(3.27f)
                arcTo(2f, 2f, 0f, false, true, 5f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(1.26f)
                close()
                moveTo(13f, 6f)
                verticalLineToRelative(0.2f)
                curveToRelative(-0.32f, -0.08f, -0.66f, -0.15f, -1f, -0.18f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2f)
                lineToRelative(2.09f, -1.52f)
                curveToRelative(0.06f, 0.36f, 0.16f, 0.7f, 0.29f, 1.03f)
                lineToRelative(-1.8f, 1.3f)
                arcTo(1f, 1f, 0f, false, true, 3f, 14f)
                verticalLineToRelative(-1f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveToRelative(3f, 5.5f)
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
