package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageShadow20: ImageVector
    get() {
        if (_ImageShadow20 != null) {
            return _ImageShadow20!!
        }
        _ImageShadow20 = ImageVector.Builder(
            name = "ImageShadow20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(5f)
                close()
                moveTo(3f, 5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -0.28f, 1.02f)
                lineTo(9.2f, 8.49f)
                arcToRelative(1.7f, 1.7f, 0f, false, false, -2.4f, 0f)
                lineToRelative(-3.52f, 3.53f)
                arcTo(2f, 2f, 0f, false, true, 3f, 11f)
                verticalLineTo(5f)
                close()
                moveToRelative(5.5f, 4.2f)
                lineToRelative(3.52f, 3.52f)
                arcTo(2f, 2f, 0f, false, true, 11f, 13f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -1.02f, -0.28f)
                lineTo(7.51f, 9.2f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, 0.98f, 0f)
                close()
                moveTo(11f, 6f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(-5f, 9f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(3f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                verticalLineToRelative(5f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _ImageShadow20!!
    }

@Suppress("ObjectPropertyName")
private var _ImageShadow20: ImageVector? = null
