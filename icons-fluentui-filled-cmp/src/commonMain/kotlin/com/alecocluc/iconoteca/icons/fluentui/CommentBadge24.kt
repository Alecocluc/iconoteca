package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommentBadge24: ImageVector
    get() {
        if (_CommentBadge24 != null) {
            return _CommentBadge24!!
        }
        _CommentBadge24 = ImageVector.Builder(
            name = "CommentBadge24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.5f, 7f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
                moveToRelative(0f, 1f)
                curveToRelative(0.54f, 0f, 1.05f, -0.12f, 1.5f, -0.34f)
                verticalLineToRelative(7.09f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(13f)
                lineToRelative(-5f, 3.75f)
                curveToRelative(-0.82f, 0.62f, -2f, 0.03f, -2f, -1f)
                verticalLineTo(18f)
                horizontalLineToRelative(-0.75f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 14.75f)
                verticalLineToRelative(-8.5f)
                curveTo(2f, 4.45f, 3.46f, 3f, 5.25f, 3f)
                horizontalLineToRelative(12.09f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.16f, 5f)
                close()
            }
        }.build()
        return _CommentBadge24!!
    }

@Suppress("ObjectPropertyName")
private var _CommentBadge24: ImageVector? = null
