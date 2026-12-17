package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommentMention24: ImageVector
    get() {
        if (_CommentMention24 != null) {
            return _CommentMention24!!
        }
        _CommentMention24 = ImageVector.Builder(
            name = "CommentMention24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 6f)
                arcTo(4f, 4f, 0f, false, true, 22f, 6f)
                verticalLineToRelative(0.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0.3f, 3.73f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 3.2f, -0.98f)
                verticalLineToRelative(-0.74f)
                arcToRelative(5f, 5f, 0f, true, false, -2.22f, 4.16f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.56f, -0.83f)
                arcTo(4f, 4f, 0f, false, true, 14f, 6f)
                close()
                moveToRelative(4f, 1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
                moveTo(5.25f, 3f)
                horizontalLineToRelative(7.55f)
                arcToRelative(6f, 6f, 0f, false, false, 9.2f, 7.47f)
                verticalLineToRelative(4.28f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(13f)
                lineToRelative(-5f, 3.75f)
                curveToRelative(-0.82f, 0.62f, -2f, 0.03f, -2f, -1f)
                verticalLineTo(18f)
                horizontalLineToRelative(-0.75f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 14.75f)
                verticalLineToRelative(-8.5f)
                curveTo(2f, 4.45f, 3.46f, 3f, 5.25f, 3f)
                close()
            }
        }.build()
        return _CommentMention24!!
    }

@Suppress("ObjectPropertyName")
private var _CommentMention24: ImageVector? = null
