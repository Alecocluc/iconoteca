package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommentBadge28: ImageVector
    get() {
        if (_CommentBadge28 != null) {
            return _CommentBadge28!!
        }
        _CommentBadge28 = ImageVector.Builder(
            name = "CommentBadge28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.54f, 3f)
                arcTo(4f, 4f, 0f, false, false, 26f, 8.46f)
                verticalLineToRelative(8.79f)
                arcTo(3.75f, 3.75f, 0f, false, true, 22.25f, 21f)
                horizontalLineToRelative(-5.94f)
                lineToRelative(-6.54f, 4.71f)
                curveTo(8.62f, 26.55f, 7f, 25.72f, 7f, 24.3f)
                verticalLineTo(21f)
                horizontalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 17.25f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.75f, 3f)
                horizontalLineToRelative(14.79f)
                close()
                moveTo(24f, 2f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -6f)
                close()
            }
        }.build()
        return _CommentBadge28!!
    }

@Suppress("ObjectPropertyName")
private var _CommentBadge28: ImageVector? = null
