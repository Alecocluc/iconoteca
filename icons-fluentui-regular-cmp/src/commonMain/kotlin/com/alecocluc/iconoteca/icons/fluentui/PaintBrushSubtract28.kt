package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PaintBrushSubtract28: ImageVector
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
                moveTo(6.75f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(13.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 8.75f, 19f)
                horizontalLineTo(11f)
                verticalLineToRelative(4f)
                arcToRelative(3f, 3f, 0f, false, false, 4.16f, 2.77f)
                arcToRelative(7.53f, 7.53f, 0f, false, true, -1.01f, -1.28f)
                lineToRelative(-0.15f, 0.01f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineToRelative(-4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-3f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(14.5f)
                horizontalLineTo(16f)
                arcToRelative(7.47f, 7.47f, 0f, false, true, 6f, -1.35f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(6.75f)
                close()
                moveTo(20.5f, 13f)
                horizontalLineToRelative(-13f)
                verticalLineTo(3.5f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(3.5f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(3.5f)
                horizontalLineToRelative(1.5f)
                verticalLineTo(13f)
                close()
                moveToRelative(0f, 14f)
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
