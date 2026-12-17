package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageBorder20: ImageVector
    get() {
        if (_ImageBorder20 != null) {
            return _ImageBorder20!!
        }
        _ImageBorder20 = ImageVector.Builder(
            name = "ImageBorder20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 6f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(7.78f)
                lineTo(11.2f, 11f)
                arcToRelative(1.7f, 1.7f, 0f, false, false, -2.4f, 0f)
                lineTo(6f, 13.8f)
                verticalLineTo(6f)
                close()
                moveToRelative(5.5f, 1.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(-1f, 4.2f)
                lineToRelative(2.3f, 2.3f)
                horizontalLineTo(7.2f)
                lineToRelative(2.3f, -2.3f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, 1f, 0f)
                close()
                moveTo(3f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                close()
                moveToRelative(3f, -1f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _ImageBorder20!!
    }

@Suppress("ObjectPropertyName")
private var _ImageBorder20: ImageVector? = null
