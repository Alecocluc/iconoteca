package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageCopy20: ImageVector
    get() {
        if (_ImageCopy20 != null) {
            return _ImageCopy20!!
        }
        _ImageCopy20 = ImageVector.Builder(
            name = "ImageCopy20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.65f, -0.2f, 1.25f, -0.55f, 1.74f)
                lineTo(12.2f, 9.5f)
                arcToRelative(1.71f, 1.71f, 0f, false, false, -2.42f, 0f)
                lineToRelative(-4.24f, 4.24f)
                arcTo(2.99f, 2.99f, 0f, false, true, 5f, 12f)
                verticalLineTo(6f)
                close()
                moveToRelative(8.5f, 1.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(-2f, 2.7f)
                lineToRelative(4.24f, 4.25f)
                curveToRelative(-0.5f, 0.34f, -1.1f, 0.55f, -1.74f, 0.55f)
                horizontalLineTo(8f)
                curveToRelative(-0.65f, 0f, -1.25f, -0.2f, -1.74f, -0.55f)
                lineToRelative(4.24f, -4.24f)
                arcToRelative(0.71f, 0.71f, 0f, false, true, 1f, 0f)
                close()
                moveToRelative(2.74f, 5.8f)
                arcTo(3f, 3f, 0f, false, true, 12f, 17f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 12.5f)
                verticalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, true, 1f, -2.24f)
                verticalLineToRelative(6.74f)
                arcTo(3.5f, 3.5f, 0f, false, false, 7.5f, 16f)
                horizontalLineToRelative(6.74f)
                close()
            }
        }.build()
        return _ImageCopy20!!
    }

@Suppress("ObjectPropertyName")
private var _ImageCopy20: ImageVector? = null
