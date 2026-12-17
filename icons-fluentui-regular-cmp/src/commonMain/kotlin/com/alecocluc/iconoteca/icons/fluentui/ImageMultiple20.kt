package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageMultiple20: ImageVector
    get() {
        if (_ImageMultiple20 != null) {
            return _ImageMultiple20!!
        }
        _ImageMultiple20 = ImageVector.Builder(
            name = "ImageMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 7.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveTo(3f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                close()
                moveToRelative(3f, -2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.37f, 0.1f, 0.72f, 0.28f, 1.02f)
                lineToRelative(3.3f, -3.31f)
                arcToRelative(2f, 2f, 0f, false, true, 2.83f, 0f)
                lineToRelative(3.31f, 3.3f)
                arcTo(2f, 2f, 0f, false, false, 14f, 12f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(3.7f, 6.41f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-3.32f, 3.31f)
                arcTo(2f, 2f, 0f, false, false, 6f, 14f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 1.02f, -0.28f)
                lineToRelative(-3.31f, -3.3f)
                close()
                moveTo(8f, 17f)
                arcToRelative(3f, 3f, 0f, false, true, -2.24f, -1f)
                horizontalLineToRelative(6.74f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineTo(5.76f)
                arcTo(3f, 3f, 0f, false, true, 17f, 8f)
                verticalLineToRelative(4.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineTo(8f)
                close()
            }
        }.build()
        return _ImageMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _ImageMultiple20: ImageVector? = null
