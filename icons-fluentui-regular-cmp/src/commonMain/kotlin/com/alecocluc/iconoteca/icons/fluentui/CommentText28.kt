package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentText28: ImageVector
    get() {
        if (_CommentText28 != null) {
            return _CommentText28!!
        }
        _CommentText28 = ImageVector.Builder(
            name = "CommentText28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 6.75f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(16.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-6.43f)
                lineToRelative(-6.92f, 5f)
                curveToRelative(-0.17f, 0.12f, -0.4f, 0f, -0.4f, -0.2f)
                verticalLineToRelative(-4.8f)
                horizontalLineTo(5.75f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineTo(6.75f)
                close()
                moveTo(5.75f, 3f)
                arcTo(3.75f, 3.75f, 0f, false, false, 2f, 6.75f)
                verticalLineToRelative(10.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5.75f, 21f)
                horizontalLineTo(7f)
                verticalLineToRelative(3.3f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 2.77f, 1.41f)
                lineTo(16.31f, 21f)
                horizontalLineToRelative(5.94f)
                arcTo(3.75f, 3.75f, 0f, false, false, 26f, 17.25f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 22.25f, 3f)
                horizontalLineTo(5.75f)
                close()
                moveToRelative(6.5f, 10.5f)
                horizontalLineToRelative(9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(-3f, -1.5f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveToRelative(-2.5f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(12f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _CommentText28!!
    }

@Suppress("ObjectPropertyName")
private var _CommentText28: ImageVector? = null
