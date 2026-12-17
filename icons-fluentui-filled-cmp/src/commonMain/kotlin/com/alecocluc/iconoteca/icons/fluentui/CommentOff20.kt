package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommentOff20: ImageVector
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
                moveTo(18f, 12.28f)
                curveToRelative(0f, 0.97f, -0.55f, 1.81f, -1.35f, 2.25f)
                lineTo(5.12f, 3f)
                horizontalLineTo(15.4f)
                curveTo(16.84f, 3f, 18f, 4.15f, 18f, 5.57f)
                verticalLineToRelative(6.7f)
                close()
            }
        }.build()
        return _CommentOff20!!
    }

@Suppress("ObjectPropertyName")
private var _CommentOff20: ImageVector? = null
