package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentOff20: ImageVector
    get() {
        if (_CommentOff20 != null) {
            return _CommentOff20!!
        }
        _CommentOff20 = ImageVector.Builder(
            name = "CommentOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(0.76f, 0.77f)
                curveTo(2.35f, 4.09f, 2f, 4.79f, 2f, 5.57f)
                verticalLineToRelative(6.7f)
                arcToRelative(2.58f, 2.58f, 0f, false, false, 2.6f, 2.57f)
                horizontalLineToRelative(0.6f)
                verticalLineToRelative(2.17f)
                curveToRelative(0f, 0.22f, 0.07f, 0.42f, 0.2f, 0.6f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0.2f)
                lineToRelative(4.01f, -2.97f)
                horizontalLineToRelative(3.33f)
                lineToRelative(3f, 3.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.71f, -0.7f)
                lineToRelative(-2.3f, -2.31f)
                lineTo(3.82f, 3.12f)
                lineToRelative(-0.97f, -0.97f)
                close()
                moveToRelative(10.29f, 11.7f)
                horizontalLineToRelative(-2.66f)
                lineTo(6.21f, 17f)
                horizontalLineTo(6.2f)
                verticalLineToRelative(-3.16f)
                horizontalLineTo(4.6f)
                curveToRelative(-0.9f, 0f, -1.6f, -0.71f, -1.6f, -1.56f)
                verticalLineTo(5.57f)
                curveToRelative(0f, -0.5f, 0.24f, -0.95f, 0.62f, -1.24f)
                lineToRelative(9.52f, 9.51f)
                close()
                moveTo(17f, 12.27f)
                curveToRelative(0f, 0.69f, -0.46f, 1.28f, -1.11f, 1.49f)
                lineToRelative(0.76f, 0.76f)
                arcTo(2.56f, 2.56f, 0f, false, false, 18f, 12.28f)
                verticalLineTo(5.57f)
                arcTo(2.58f, 2.58f, 0f, false, false, 15.4f, 3f)
                horizontalLineTo(5.12f)
                lineToRelative(1f, 1f)
                horizontalLineToRelative(9.28f)
                curveToRelative(0.9f, 0f, 1.6f, 0.71f, 1.6f, 1.57f)
                verticalLineToRelative(6.7f)
                close()
            }
        }.build()
        return _CommentOff20!!
    }

@Suppress("ObjectPropertyName")
private var _CommentOff20: ImageVector? = null
