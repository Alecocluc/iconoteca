package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommentMultiple24: ImageVector
    get() {
        if (_CommentMultiple24 != null) {
            return _CommentMultiple24!!
        }
        _CommentMultiple24 = ImageVector.Builder(
            name = "CommentMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 5f)
                horizontalLineToRelative(-0.24f)
                curveToRelative(0.57f, -0.9f, 1.59f, -1.5f, 2.74f, -1.5f)
                horizontalLineToRelative(8f)
                arcToRelative(5.75f, 5.75f, 0f, false, true, 5.75f, 5.75f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 1.15f, -0.6f, 2.17f, -1.5f, 2.74f)
                verticalLineTo(9.25f)
                curveTo(20f, 6.9f, 18.1f, 5f, 15.75f, 5f)
                horizontalLineTo(5.25f)
                close()
                moveTo(2f, 9.25f)
                curveTo(2f, 7.45f, 3.46f, 6f, 5.25f, 6f)
                horizontalLineToRelative(10.5f)
                curveTo(17.55f, 6f, 19f, 7.46f, 19f, 9.25f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-5f)
                lineToRelative(-3.76f, 2.76f)
                curveToRelative(-0.83f, 0.6f, -1.99f, 0.02f, -1.99f, -1f)
                verticalLineToRelative(-1.77f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3f, -3.24f)
                verticalLineToRelative(-6.5f)
                close()
            }
        }.build()
        return _CommentMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _CommentMultiple24: ImageVector? = null
