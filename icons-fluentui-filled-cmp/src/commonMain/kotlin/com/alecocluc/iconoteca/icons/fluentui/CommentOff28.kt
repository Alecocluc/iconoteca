package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommentOff28: ImageVector
    get() {
        if (_CommentOff28 != null) {
            return _CommentOff28!!
        }
        _CommentOff28 = ImageVector.Builder(
            name = "CommentOff28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(0.85f, 0.85f)
                arcTo(3.74f, 3.74f, 0f, false, false, 2f, 6.75f)
                verticalLineToRelative(10.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5.75f, 21f)
                horizontalLineTo(7f)
                verticalLineToRelative(3.3f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 2.77f, 1.41f)
                lineTo(16.31f, 21f)
                horizontalLineToRelative(3.63f)
                lineToRelative(4.78f, 4.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(2.9f, 0.78f)
                lineToRelative(17.65f, 17.65f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 2.17f, -3.4f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 22.25f, 3f)
                horizontalLineTo(6.18f)
                close()
            }
        }.build()
        return _CommentOff28!!
    }

@Suppress("ObjectPropertyName")
private var _CommentOff28: ImageVector? = null
