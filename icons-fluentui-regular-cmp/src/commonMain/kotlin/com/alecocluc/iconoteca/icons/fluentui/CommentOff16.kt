package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentOff16: ImageVector
    get() {
        if (_CommentOff16 != null) {
            return _CommentOff16!!
        }
        _CommentOff16 = ImageVector.Builder(
            name = "CommentOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11.3f, 12f)
                lineToRelative(2.85f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(0.73f, 0.74f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 4.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.5f, 12f)
                horizontalLineTo(4f)
                verticalLineToRelative(1.94f)
                curveToRelative(0f, 0.84f, 1f, 1.3f, 1.63f, 0.74f)
                lineTo(8.69f, 12f)
                horizontalLineToRelative(2.6f)
                close()
                moveToRelative(-1f, -1f)
                horizontalLineTo(8.3f)
                lineTo(5f, 13.9f)
                verticalLineTo(11f)
                horizontalLineTo(3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 9.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.49f, 0.23f, -0.92f, 0.6f, -1.2f)
                lineToRelative(7.7f, 7.7f)
                close()
                moveTo(14f, 9.5f)
                curveToRelative(0f, 0.64f, -0.4f, 1.2f, -0.97f, 1.4f)
                lineToRelative(0.74f, 0.75f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15f, 9.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 2f)
                horizontalLineTo(4.12f)
                lineToRelative(1f, 1f)
                horizontalLineToRelative(7.38f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _CommentOff16!!
    }

@Suppress("ObjectPropertyName")
private var _CommentOff16: ImageVector? = null
