package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentText24: ImageVector
    get() {
        if (_CommentText24 != null) {
            return _CommentText24!!
        }
        _CommentText24 = ImageVector.Builder(
            name = "CommentText24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 14.75f)
                curveTo(2f, 16.55f, 3.46f, 18f, 5.25f, 18f)
                horizontalLineTo(6f)
                verticalLineToRelative(2.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2f, 1f)
                lineTo(13f, 18f)
                horizontalLineToRelative(5.74f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-8.5f)
                curveTo(22f, 4.45f, 20.54f, 3f, 18.75f, 3f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 6.25f)
                verticalLineToRelative(8.5f)
                close()
                moveToRelative(16.75f, 1.75f)
                horizontalLineToRelative(-6.24f)
                lineTo(7.5f, 20.25f)
                verticalLineTo(16.5f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-8.5f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(13.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                close()
                moveToRelative(-7.5f, -4.5f)
                horizontalLineToRelative(7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(-3f, -1.5f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveToRelative(-2.5f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(10f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _CommentText24!!
    }

@Suppress("ObjectPropertyName")
private var _CommentText24: ImageVector? = null
