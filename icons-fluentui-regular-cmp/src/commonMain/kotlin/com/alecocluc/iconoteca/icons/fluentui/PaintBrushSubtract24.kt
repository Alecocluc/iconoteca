package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PaintBrushSubtract24: ImageVector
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
                moveTo(5.75f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(3f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 3.21f, 2.4f)
                curveToRelative(-0.4f, -0.43f, -0.73f, -0.92f, -1f, -1.44f)
                arcToRelative(1f, 1f, 0f, false, true, -0.71f, -0.96f)
                verticalLineToRelative(-3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(12.5f)
                horizontalLineToRelative(6.85f)
                arcToRelative(6.47f, 6.47f, 0f, false, true, 4.09f, -1.5f)
                horizontalLineTo(6.5f)
                verticalLineTo(3.5f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.5f, 0f)
                verticalLineTo(3.5f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.5f, 0f)
                verticalLineTo(3.5f)
                horizontalLineToRelative(1f)
                verticalLineTo(11f)
                curveToRelative(0.52f, 0f, 1.02f, 0.06f, 1.5f, 0.17f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(5.75f)
                close()
                moveTo(17.5f, 12f)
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
