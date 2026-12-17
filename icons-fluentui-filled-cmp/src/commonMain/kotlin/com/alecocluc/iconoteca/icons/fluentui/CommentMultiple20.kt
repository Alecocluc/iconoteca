package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommentMultiple20: ImageVector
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
                moveTo(17f, 7.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 13.5f, 4f)
                horizontalLineToRelative(-9f)
                curveToRelative(0.46f, -0.6f, 1.18f, -1f, 2f, -1f)
                horizontalLineToRelative(7f)
                arcTo(4.5f, 4.5f, 0f, false, true, 18f, 7.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.82f, -0.4f, 1.54f, -1f, 2f)
                verticalLineToRelative(-6f)
                close()
                moveToRelative(-15f, 0f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 5f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 16f, 7.5f)
                verticalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(9.06f)
                lineToRelative(-2.47f, 1.8f)
                arcTo(1f, 1f, 0f, false, true, 5f, 17f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 13.5f)
                verticalLineToRelative(-6f)
                close()
            }
        }.build()
        return _CommentMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _CommentMultiple20: ImageVector? = null
