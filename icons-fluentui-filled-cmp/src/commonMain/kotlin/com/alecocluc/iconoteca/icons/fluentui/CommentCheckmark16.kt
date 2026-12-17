package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommentCheckmark16: ImageVector
    get() {
        if (_CommentCheckmark16 != null) {
            return _CommentCheckmark16!!
        }
        _CommentCheckmark16 = ImageVector.Builder(
            name = "CommentCheckmark16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 9f, 0f)
                close()
                moveToRelative(-2.15f, -1.85f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-1f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(0.65f, 0.64f)
                lineToRelative(2.65f, -2.64f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
                moveTo(10.5f, 11f)
                arcTo(5.5f, 5.5f, 0f, false, false, 15f, 8.66f)
                verticalLineToRelative(0.84f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(8.69f)
                lineToRelative(-3.06f, 2.68f)
                arcTo(0.98f, 0.98f, 0f, false, true, 4f, 13.94f)
                verticalLineTo(12f)
                horizontalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 9.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 2f)
                horizontalLineToRelative(2.76f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 4.24f, 9f)
                close()
            }
        }.build()
        return _CommentCheckmark16!!
    }

@Suppress("ObjectPropertyName")
private var _CommentCheckmark16: ImageVector? = null
