package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.CommentAdd32: ImageVector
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
                curveToRelative(-0.3f, 0.37f, -0.64f, 0.73f, -1f, 1.05f)
                verticalLineToRelative(3.79f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-7.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.32f, 0.12f)
                lineToRelative(-6.77f, 5.73f)
                arcTo(0.98f, 0.98f, 0f, false, true, 9f, 28.1f)
                verticalLineToRelative(-4.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-2f)
                arcTo(3.5f, 3.5f, 0f, false, true, 3f, 19.5f)
                verticalLineToRelative(-12f)
                arcTo(3.5f, 3.5f, 0f, false, true, 6.5f, 4f)
                horizontalLineToRelative(9.02f)
                curveToRelative(0.23f, -0.35f, 0.49f, -0.69f, 0.77f, -1f)
                horizontalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 7.5f)
                verticalLineToRelative(12f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 24f)
                horizontalLineTo(8f)
                verticalLineToRelative(4.1f)
                curveToRelative(0f, 1.7f, 1.97f, 2.6f, 3.26f, 1.52f)
                lineTo(17.88f, 24f)
                horizontalLineToRelative(7.62f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                close()
            }
        }.build()
        return _CommentAdd32!!
    }

@Suppress("ObjectPropertyName")
private var _CommentAdd32: ImageVector? = null
