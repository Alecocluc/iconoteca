package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommentLink28: ImageVector
    get() {
        if (_CommentLink28 != null) {
            return _CommentLink28!!
        }
        _CommentLink28 = ImageVector.Builder(
            name = "CommentLink28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 3.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, 4.5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, 0f, -7.5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-0.5f)
                close()
                moveTo(17f, 5.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(23.25f, 8f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, -4.5f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, 0f, 7.5f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(0.5f)
                close()
                moveTo(13f, 5.75f)
                curveToRelative(0f, -1.02f, 0.32f, -1.97f, 0.88f, -2.75f)
                horizontalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 2f, 6.75f)
                verticalLineToRelative(10.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5.75f, 21f)
                horizontalLineTo(7f)
                verticalLineToRelative(3.3f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 2.77f, 1.41f)
                lineTo(16.31f, 21f)
                horizontalLineToRelative(5.94f)
                arcTo(3.75f, 3.75f, 0f, false, false, 26f, 17.25f)
                verticalLineTo(9.62f)
                curveToRelative(-0.78f, 0.56f, -1.73f, 0.88f, -2.75f, 0.88f)
                horizontalLineToRelative(-5.5f)
                arcTo(4.75f, 4.75f, 0f, false, true, 13f, 5.75f)
                close()
            }
        }.build()
        return _CommentLink28!!
    }

@Suppress("ObjectPropertyName")
private var _CommentLink28: ImageVector? = null
