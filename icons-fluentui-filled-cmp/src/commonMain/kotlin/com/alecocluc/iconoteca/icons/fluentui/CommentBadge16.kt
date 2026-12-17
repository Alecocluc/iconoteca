package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommentBadge16: ImageVector
    get() {
        if (_CommentBadge16 != null) {
            return _CommentBadge16!!
        }
        _CommentBadge16 = ImageVector.Builder(
            name = "CommentBadge16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 5f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveTo(3.5f, 2f)
                horizontalLineToRelative(7.67f)
                arcTo(3f, 3f, 0f, false, false, 15f, 5.83f)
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
                close()
            }
        }.build()
        return _CommentBadge16!!
    }

@Suppress("ObjectPropertyName")
private var _CommentBadge16: ImageVector? = null
