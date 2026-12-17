package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentMention24: ImageVector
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
                moveTo(18f, 2f)
                arcToRelative(4f, 4f, 0f, true, false, 2.22f, 7.34f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.56f, 0.83f)
                arcTo(5f, 5f, 0f, true, true, 23f, 6f)
                verticalLineToRelative(0.75f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -3.2f, 0.98f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15.5f, 6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(6f)
                arcTo(4f, 4f, 0f, false, false, 18f, 2f)
                close()
                moveToRelative(-1.5f, 4f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                close()
                moveToRelative(5.5f, 8.75f)
                verticalLineToRelative(-4.28f)
                arcToRelative(6f, 6f, 0f, false, true, -1.5f, 0.99f)
                verticalLineToRelative(3.29f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-6.24f)
                lineTo(7.5f, 20.25f)
                verticalLineTo(16.5f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-8.5f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(6.94f)
                curveToRelative(0.14f, -0.53f, 0.34f, -1.04f, 0.61f, -1.5f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 6.25f)
                verticalLineToRelative(8.5f)
                curveTo(2f, 16.55f, 3.46f, 18f, 5.25f, 18f)
                horizontalLineTo(6f)
                verticalLineToRelative(2.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2f, 1f)
                lineTo(13f, 18f)
                horizontalLineToRelative(5.74f)
                curveToRelative(1.8f, 0f, 3.25f, -1.45f, 3.25f, -3.25f)
                close()
            }
        }.build()
        return _CommentMention24!!
    }

@Suppress("ObjectPropertyName")
private var _CommentMention24: ImageVector? = null
