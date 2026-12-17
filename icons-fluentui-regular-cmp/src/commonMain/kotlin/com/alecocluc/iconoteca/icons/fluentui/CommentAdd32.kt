package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentAdd32: ImageVector
    get() {
        if (_CommentAdd32 != null) {
            return _CommentAdd32!!
        }
        _CommentAdd32 = ImageVector.Builder(
            name = "CommentAdd32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 16.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 0f, -15f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 0f, 15f)
                close()
                moveToRelative(1f, -12.25f)
                verticalLineTo(8f)
                horizontalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(24f)
                verticalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(-3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.75f)
                verticalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveToRelative(6f, 15.25f)
                verticalLineToRelative(-4.84f)
                arcToRelative(9.05f, 9.05f, 0f, false, true, -2f, 1.82f)
                verticalLineToRelative(3.02f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-8f)
                arcToRelative(1f, 1f, 0f, false, false, -0.65f, 0.24f)
                lineTo(10f, 28.08f)
                verticalLineTo(23f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 19.5f)
                verticalLineToRelative(-12f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 5f)
                horizontalLineToRelative(8.44f)
                curveToRelative(0.36f, -0.73f, 0.81f, -1.4f, 1.35f, -2f)
                horizontalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 7.5f)
                verticalLineToRelative(12f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 24f)
                horizontalLineTo(8f)
                verticalLineToRelative(4.08f)
                arcToRelative(2f, 2f, 0f, false, false, 3.3f, 1.52f)
                lineToRelative(6.57f, -5.6f)
                horizontalLineToRelative(7.63f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                close()
            }
        }.build()
        return _CommentAdd32!!
    }

@Suppress("ObjectPropertyName")
private var _CommentAdd32: ImageVector? = null
