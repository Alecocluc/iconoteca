package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommentAdd12: ImageVector
    get() {
        if (_CommentAdd12 != null) {
            return _CommentAdd12!!
        }
        _CommentAdd12 = ImageVector.Builder(
            name = "CommentAdd12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
                moveToRelative(-3f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(3f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(8f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(4f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(9f)
                verticalLineTo(1.5f)
                close()
                moveTo(8.5f, 8f)
                curveToRelative(0.92f, 0f, 1.77f, -0.28f, 2.48f, -0.75f)
                arcTo(2f, 2f, 0f, false, true, 9f, 9f)
                horizontalLineTo(6.65f)
                lineToRelative(-2.87f, 1.92f)
                arcTo(0.5f, 0.5f, 0f, false, true, 3f, 10.5f)
                verticalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(1.76f)
                arcTo(4.5f, 4.5f, 0f, false, false, 8.5f, 8f)
                close()
            }
        }.build()
        return _CommentAdd12!!
    }

@Suppress("ObjectPropertyName")
private var _CommentAdd12: ImageVector? = null
