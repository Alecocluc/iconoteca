package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentOff28: ImageVector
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
                moveTo(18.44f, 19.5f)
                horizontalLineToRelative(-2.62f)
                lineToRelative(-6.92f, 5f)
                curveToRelative(-0.17f, 0.12f, -0.4f, 0f, -0.4f, -0.2f)
                verticalLineToRelative(-4.8f)
                horizontalLineTo(5.75f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.6f, 0.24f, -1.16f, 0.63f, -1.56f)
                lineToRelative(14.3f, 14.31f)
                close()
                moveTo(6.18f, 3f)
                lineToRelative(1.5f, 1.5f)
                horizontalLineToRelative(14.57f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 1.1f, -0.8f, 2.03f, -1.85f, 2.22f)
                lineToRelative(1.18f, 1.18f)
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
