package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.PaintBrush32: ImageVector
    get() {
        if (_PaintBrush32 != null) {
            return _PaintBrush32!!
        }
        _PaintBrush32 = ImageVector.Builder(
            name = "PaintBrush32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(15.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 9.5f, 22f)
                horizontalLineTo(12f)
                verticalLineToRelative(4f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(2.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(7f)
                close()
                moveToRelative(11f, 1f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(12f)
                horizontalLineTo(7f)
                verticalLineTo(3f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(3f)
                close()
                moveTo(7f, 16f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(2.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(20f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(9.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7f, 18.5f)
                verticalLineTo(16f)
                close()
            }
        }.build()
        return _PaintBrush32!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrush32: ImageVector? = null
