package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommentMultiple24: ImageVector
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
                moveTo(5f, 5f)
                horizontalLineToRelative(10.75f)
                curveTo(18.1f, 5f, 20f, 6.9f, 20f, 9.25f)
                verticalLineToRelative(6.74f)
                curveToRelative(0.9f, -0.57f, 1.5f, -1.59f, 1.5f, -2.74f)
                verticalLineToRelative(-4f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, -5.75f, -5.75f)
                horizontalLineToRelative(-8f)
                curveToRelative(-1.15f, 0f, -2.17f, 0.6f, -2.74f, 1.5f)
                close()
                moveToRelative(0.25f, 1f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 9.25f)
                verticalLineToRelative(6.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 3f, 3.24f)
                verticalLineToRelative(1.76f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.99f, 1f)
                lineTo(10.75f, 19f)
                horizontalLineToRelative(5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-6.5f)
                curveTo(19f, 7.45f, 17.54f, 6f, 15.75f, 6f)
                horizontalLineTo(5.25f)
                close()
                moveTo(3.5f, 9.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-5.5f)
                lineTo(6.5f, 20.26f)
                verticalLineTo(17.5f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-6.5f)
                close()
            }
        }.build()
        return _CommentMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _CommentMultiple24: ImageVector? = null
