package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PaintBrushSubtract24: ImageVector
    get() {
        if (_PaintBrushSubtract24 != null) {
            return _PaintBrushSubtract24!!
        }
        _PaintBrushSubtract24 = ImageVector.Builder(
            name = "PaintBrushSubtract24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 5.25f)
                verticalLineTo(2f)
                horizontalLineTo(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(11f)
                horizontalLineToRelative(14f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(16.5f)
                verticalLineToRelative(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(2f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                close()
                moveTo(11f, 17.5f)
                curveToRelative(0f, -2.01f, 0.91f, -3.8f, 2.35f, -5f)
                horizontalLineTo(5f)
                verticalLineToRelative(1.75f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(3f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 3.21f, 2.4f)
                arcTo(6.48f, 6.48f, 0f, false, true, 11f, 17.5f)
                close()
                moveToRelative(6.5f, -5.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(3f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6f)
                close()
            }
        }.build()
        return _PaintBrushSubtract24!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrushSubtract24: ImageVector? = null
