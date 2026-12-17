package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentBadge48: ImageVector
    get() {
        if (_CommentBadge48 != null) {
            return _CommentBadge48!!
        }
        _CommentBadge48 = ImageVector.Builder(
            name = "CommentBadge48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(34.67f, 6f)
                curveToRelative(-0.36f, 0.77f, -0.59f, 1.61f, -0.65f, 2.5f)
                horizontalLineTo(11.25f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, -4.75f, 4.75f)
                verticalLineToRelative(15.5f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 4.75f, 4.75f)
                horizontalLineToRelative(3.25f)
                verticalLineToRelative(7.84f)
                lineToRelative(11.1f, -7.84f)
                horizontalLineToRelative(11.15f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 4.75f, -4.75f)
                verticalLineTo(15.98f)
                curveToRelative(0.89f, -0.06f, 1.73f, -0.29f, 2.5f, -0.65f)
                verticalLineToRelative(13.42f)
                curveToRelative(0f, 4f, -3.25f, 7.25f, -7.25f, 7.25f)
                horizontalLineTo(26.4f)
                lineToRelative(-10.85f, 7.66f)
                arcTo(2.25f, 2.25f, 0f, false, true, 12f, 41.82f)
                verticalLineTo(36f)
                horizontalLineToRelative(-0.75f)
                curveTo(7.25f, 36f, 4f, 32.75f, 4f, 28.75f)
                verticalLineToRelative(-15.5f)
                curveTo(4f, 9.25f, 7.25f, 6f, 11.25f, 6f)
                horizontalLineToRelative(23.42f)
                close()
                moveTo(41f, 4f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
            }
        }.build()
        return _CommentBadge48!!
    }

@Suppress("ObjectPropertyName")
private var _CommentBadge48: ImageVector? = null
