package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PaintBrushSubtract28: ImageVector
    get() {
        if (_PaintBrushSubtract28 != null) {
            return _PaintBrushSubtract28!!
        }
        _PaintBrushSubtract28 = ImageVector.Builder(
            name = "PaintBrushSubtract28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(2f)
                horizontalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(13f)
                horizontalLineToRelative(16f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(20f)
                verticalLineToRelative(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(2f)
                horizontalLineTo(17f)
                verticalLineToRelative(4.25f)
                close()
                moveTo(13f, 20.5f)
                arcToRelative(7.49f, 7.49f, 0f, false, true, 3f, -6f)
                horizontalLineTo(6f)
                verticalLineToRelative(1.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 8.75f, 19f)
                horizontalLineTo(11f)
                verticalLineToRelative(4f)
                arcToRelative(3f, 3f, 0f, false, false, 4.16f, 2.77f)
                arcTo(7.48f, 7.48f, 0f, false, true, 13f, 20.5f)
                close()
                moveToRelative(7.5f, 6.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 0f, -13f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 0f, 13f)
                close()
                moveTo(16f, 20.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _PaintBrushSubtract28!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrushSubtract28: ImageVector? = null
