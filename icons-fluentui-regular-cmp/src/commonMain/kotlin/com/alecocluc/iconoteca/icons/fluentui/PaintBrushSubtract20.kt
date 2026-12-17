package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PaintBrushSubtract20: ImageVector
    get() {
        if (_PaintBrushSubtract20 != null) {
            return _PaintBrushSubtract20!!
        }
        _PaintBrushSubtract20 = ImageVector.Builder(
            name = "PaintBrushSubtract20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(11f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(3f)
                arcTo(2f, 2f, 0f, false, false, 10.25f, 18f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -0.7f, -1.1f)
                arcTo(1f, 1f, 0f, false, true, 9f, 16f)
                verticalLineToRelative(-1.29f)
                arcToRelative(5.6f, 5.6f, 0f, false, true, 0f, -0.42f)
                verticalLineTo(12.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(5.33f)
                arcTo(5.48f, 5.48f, 0f, false, true, 15f, 9.02f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(6f, 9f)
                verticalLineTo(3f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(3f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(3f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(6f)
                horizontalLineTo(6f)
                close()
                moveToRelative(8.5f, 10f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveTo(12f, 14.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _PaintBrushSubtract20!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrushSubtract20: ImageVector? = null
