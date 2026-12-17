package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentArrowRight16: ImageVector
    get() {
        if (_CommentArrowRight16 != null) {
            return _CommentArrowRight16!!
        }
        _CommentArrowRight16 = ImageVector.Builder(
            name = "CommentArrowRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 9f, 0f)
                close()
                moveToRelative(-2.15f, 0.35f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(11.29f, 6f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2.8f)
                lineToRelative(-1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, 0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.14f, 0.35f)
                close()
                moveTo(3.5f, 3f)
                horizontalLineToRelative(2.1f)
                curveToRelative(0.18f, -0.36f, 0.4f, -0.7f, 0.66f, -1f)
                horizontalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 4.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.5f, 12f)
                horizontalLineTo(4f)
                verticalLineToRelative(1.94f)
                curveToRelative(0f, 0.84f, 1f, 1.3f, 1.63f, 0.74f)
                lineTo(8.69f, 12f)
                horizontalLineToRelative(3.81f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15f, 9.5f)
                verticalLineToRelative(-0.84f)
                curveToRelative(-0.29f, 0.41f, -0.63f, 0.78f, -1.02f, 1.1f)
                arcTo(1.5f, 1.5f, 0f, false, true, 12.5f, 11f)
                horizontalLineTo(8.31f)
                lineTo(5f, 13.9f)
                verticalLineTo(11f)
                horizontalLineTo(3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 9.5f)
                verticalLineToRelative(-5f)
                curveTo(2f, 3.67f, 2.67f, 3f, 3.5f, 3f)
                close()
            }
        }.build()
        return _CommentArrowRight16!!
    }

@Suppress("ObjectPropertyName")
private var _CommentArrowRight16: ImageVector? = null
