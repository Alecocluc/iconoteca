package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommentOff16: ImageVector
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
                moveTo(15f, 9.5f)
                curveToRelative(0f, 0.92f, -0.5f, 1.72f, -1.23f, 2.15f)
                lineTo(4.12f, 2f)
                horizontalLineToRelative(8.38f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 4.5f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _CommentOff16!!
    }

@Suppress("ObjectPropertyName")
private var _CommentOff16: ImageVector? = null
