package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommentNote24: ImageVector
    get() {
        if (_CommentNote24 != null) {
            return _CommentNote24!!
        }
        _CommentNote24 = ImageVector.Builder(
            name = "CommentNote24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(7f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(0f, 3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(0f, 3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(5.25f, 3f)
                horizontalLineTo(11f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(7f)
                arcToRelative(3f, 3f, 0f, false, false, 1f, -0.17f)
                verticalLineToRelative(2.92f)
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
        return _CommentNote24!!
    }

@Suppress("ObjectPropertyName")
private var _CommentNote24: ImageVector? = null
