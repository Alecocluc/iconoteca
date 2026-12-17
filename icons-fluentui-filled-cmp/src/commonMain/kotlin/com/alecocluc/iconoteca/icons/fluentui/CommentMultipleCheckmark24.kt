package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommentMultipleCheckmark24: ImageVector
    get() {
        if (_CommentMultipleCheckmark24 != null) {
            return _CommentMultipleCheckmark24!!
        }
        _CommentMultipleCheckmark24 = ImageVector.Builder(
            name = "CommentMultipleCheckmark24",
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
                verticalLineToRelative(3.13f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -1.5f, -0.88f)
                verticalLineTo(9.25f)
                curveTo(20f, 6.9f, 18.1f, 5f, 15.75f, 5f)
                horizontalLineTo(5.25f)
                close()
                moveToRelative(12.25f, 6f)
                curveToRelative(0.52f, 0f, 1.02f, 0.06f, 1.5f, 0.17f)
                verticalLineTo(9.25f)
                curveTo(19f, 7.45f, 17.54f, 6f, 15.75f, 6f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 9.25f)
                verticalLineToRelative(6.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 3f, 3.24f)
                verticalLineToRelative(1.76f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.99f, 1f)
                lineTo(10.75f, 19f)
                horizontalLineToRelative(0.42f)
                arcToRelative(6.52f, 6.52f, 0f, false, true, 6.33f, -8f)
                close()
                moveToRelative(5.5f, 6.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-2.15f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-3.65f, 3.64f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _CommentMultipleCheckmark24!!
    }

@Suppress("ObjectPropertyName")
private var _CommentMultipleCheckmark24: ImageVector? = null
