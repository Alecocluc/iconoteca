package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommentMultipleLink20: ImageVector
    get() {
        if (_CommentMultipleLink20 != null) {
            return _CommentMultipleLink20!!
        }
        _CommentMultipleLink20 = ImageVector.Builder(
            name = "CommentMultipleLink20",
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
                verticalLineToRelative(3.84f)
                arcToRelative(3.47f, 3.47f, 0f, false, false, -1f, -0.3f)
                verticalLineTo(7.5f)
                close()
                moveTo(9.06f, 16f)
                horizontalLineToRelative(0.28f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.16f, -5f)
                horizontalLineTo(16f)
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
                moveToRelative(3.44f, -4f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.5f)
                close()
                moveToRelative(3.5f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineTo(16f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                horizontalLineTo(16f)
                close()
                moveToRelative(-4f, 2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _CommentMultipleLink20!!
    }

@Suppress("ObjectPropertyName")
private var _CommentMultipleLink20: ImageVector? = null
