package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageCopy20: ImageVector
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
                moveTo(13.5f, 7.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveTo(5f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                close()
                moveToRelative(3f, -2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.37f, 0.1f, 0.72f, 0.28f, 1.02f)
                lineTo(9.79f, 9.5f)
                arcToRelative(1.71f, 1.71f, 0f, false, true, 2.42f, 0f)
                lineToRelative(3.51f, 3.52f)
                arcTo(2f, 2f, 0f, false, false, 16f, 12f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(8f)
                close()
                moveToRelative(7.02f, 9.72f)
                lineToRelative(-3.52f, -3.51f)
                arcToRelative(0.71f, 0.71f, 0f, false, false, -1f, 0f)
                lineToRelative(-3.52f, 3.51f)
                arcTo(2f, 2f, 0f, false, false, 8f, 14f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 1.02f, -0.28f)
                close()
                moveTo(12f, 17f)
                arcToRelative(3f, 3f, 0f, false, false, 2.24f, -1f)
                horizontalLineTo(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 4f, 12.5f)
                verticalLineTo(5.76f)
                arcTo(3f, 3f, 0f, false, false, 3f, 8f)
                verticalLineToRelative(4.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 17f)
                horizontalLineTo(12f)
                close()
            }
        }.build()
        return _ImageCopy20!!
    }

@Suppress("ObjectPropertyName")
private var _ImageCopy20: ImageVector? = null
