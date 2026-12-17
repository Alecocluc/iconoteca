package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommentEdit16: ImageVector
    get() {
        if (_CommentEdit16 != null) {
            return _CommentEdit16!!
        }
        _CommentEdit16 = ImageVector.Builder(
            name = "CommentEdit16",
            defaultWidth = 17.dp,
            defaultHeight = 16.dp,
            viewportWidth = 17f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 4.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.5f, 12f)
                horizontalLineTo(4f)
                verticalLineToRelative(1.94f)
                curveToRelative(0f, 0.84f, 1f, 1.3f, 1.63f, 0.74f)
                lineToRelative(0.38f, -0.34f)
                arcToRelative(1.9f, 1.9f, 0f, false, true, 0.05f, -0.69f)
                lineToRelative(0.37f, -1.5f)
                arcToRelative(3.2f, 3.2f, 0f, false, true, 0.84f, -1.48f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(2.87f, 2.87f, 0f, false, true, 2.9f, -0.7f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 2f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(4.48f, 9.38f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(1.87f, 1.87f, 0f, true, true, 2.64f, 2.64f)
                lineToRelative(-4.83f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -1.02f, 0.58f)
                lineToRelative(-1.5f, 0.37f)
                arcToRelative(0.89f, 0.89f, 0f, false, true, -1.07f, -1.07f)
                lineToRelative(0.37f, -1.5f)
                curveToRelative(0.1f, -0.39f, 0.3f, -0.74f, 0.58f, -1.02f)
                close()
            }
        }.build()
        return _CommentEdit16!!
    }

@Suppress("ObjectPropertyName")
private var _CommentEdit16: ImageVector? = null
