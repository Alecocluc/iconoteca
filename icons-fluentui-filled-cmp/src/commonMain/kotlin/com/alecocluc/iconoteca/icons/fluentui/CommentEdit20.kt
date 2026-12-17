package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommentEdit20: ImageVector
    get() {
        if (_CommentEdit20 != null) {
            return _CommentEdit20!!
        }
        _CommentEdit20 = ImageVector.Builder(
            name = "CommentEdit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.4f, 17.6f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0.2f)
                lineTo(8f, 16.9f)
                lineToRelative(0.05f, -0.25f)
                lineToRelative(0.37f, -1.5f)
                arcToRelative(3.2f, 3.2f, 0f, false, true, 0.84f, -1.48f)
                lineToRelative(4.83f, -4.83f)
                arcTo(2.87f, 2.87f, 0f, false, true, 18f, 8.7f)
                verticalLineTo(5.57f)
                arcTo(2.58f, 2.58f, 0f, false, false, 15.4f, 3f)
                horizontalLineTo(4.6f)
                arcTo(2.58f, 2.58f, 0f, false, false, 2f, 5.57f)
                verticalLineToRelative(6.7f)
                arcToRelative(2.58f, 2.58f, 0f, false, false, 2.6f, 2.57f)
                horizontalLineToRelative(0.6f)
                verticalLineToRelative(2.17f)
                curveToRelative(0f, 0.22f, 0.07f, 0.42f, 0.2f, 0.6f)
                close()
                moveToRelative(9.4f, -8.05f)
                lineToRelative(-4.82f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, -0.58f, 1.02f)
                lineToRelative(-0.37f, 1.5f)
                arcToRelative(0.89f, 0.89f, 0f, false, false, 1.07f, 1.07f)
                lineToRelative(1.5f, -0.37f)
                curveToRelative(0.39f, -0.1f, 0.74f, -0.3f, 1.02f, -0.58f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(1.87f, 1.87f, 0f, true, false, -2.64f, -2.64f)
                close()
            }
        }.build()
        return _CommentEdit20!!
    }

@Suppress("ObjectPropertyName")
private var _CommentEdit20: ImageVector? = null
