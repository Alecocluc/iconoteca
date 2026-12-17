package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PictureInPictureEnter16: ImageVector
    get() {
        if (_PictureInPictureEnter16 != null) {
            return _PictureInPictureEnter16!!
        }
        _PictureInPictureEnter16 = ImageVector.Builder(
            name = "PictureInPictureEnter16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 4.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.5f, 12f)
                horizontalLineTo(7f)
                verticalLineToRelative(-1f)
                horizontalLineTo(3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 9.5f)
                verticalLineToRelative(-5f)
                curveTo(2f, 3.67f, 2.67f, 3f, 3.5f, 3f)
                horizontalLineToRelative(8f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(1f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-8f)
                close()
                moveToRelative(0.85f, 2.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(5.29f, 7f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, -0.14f)
                arcTo(0.5f, 0.5f, 0f, false, false, 7f, 7.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(0.8f)
                lineTo(4.35f, 4.64f)
                close()
                moveTo(9f, 9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(9f)
                close()
            }
        }.build()
        return _PictureInPictureEnter16!!
    }

@Suppress("ObjectPropertyName")
private var _PictureInPictureEnter16: ImageVector? = null
