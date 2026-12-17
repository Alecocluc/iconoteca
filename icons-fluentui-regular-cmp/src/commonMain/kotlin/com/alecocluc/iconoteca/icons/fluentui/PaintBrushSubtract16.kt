package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PaintBrushSubtract16: ImageVector
    get() {
        if (_PaintBrushSubtract16 != null) {
            return _PaintBrushSubtract16!!
        }
        _PaintBrushSubtract16 = ImageVector.Builder(
            name = "PaintBrushSubtract16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.5f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(9f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, false, 2.24f, 1.99f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -0.7f, -1.1f)
                arcTo(1f, 1f, 0f, false, true, 6f, 13f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(8f)
                horizontalLineToRelative(4.26f)
                curveToRelative(0.31f, -0.38f, 0.67f, -0.72f, 1.08f, -1f)
                horizontalLineTo(3f)
                verticalLineTo(2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(4.02f)
                arcToRelative(5.57f, 5.57f, 0f, false, true, 1f, 0f)
                verticalLineTo(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(9f, 15f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveTo(9f, 11.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _PaintBrushSubtract16!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrushSubtract16: ImageVector? = null
