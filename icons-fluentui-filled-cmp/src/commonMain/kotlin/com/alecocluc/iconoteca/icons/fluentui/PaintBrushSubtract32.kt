package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PaintBrushSubtract32: ImageVector
    get() {
        if (_PaintBrushSubtract32 != null) {
            return _PaintBrushSubtract32!!
        }
        _PaintBrushSubtract32 = ImageVector.Builder(
            name = "PaintBrushSubtract32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(2f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(11f)
                horizontalLineTo(6f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(10f)
                close()
                moveToRelative(-3f, 21f)
                curveToRelative(0f, -2.83f, 1.3f, -5.35f, 3.34f, -7f)
                horizontalLineTo(6f)
                verticalLineToRelative(2.75f)
                curveTo(6f, 20.55f, 7.46f, 22f, 9.25f, 22f)
                horizontalLineTo(12f)
                verticalLineToRelative(4f)
                arcToRelative(4f, 4f, 0f, false, false, 5.14f, 3.83f)
                arcTo(8.98f, 8.98f, 0f, false, true, 14f, 23f)
                close()
                moveToRelative(16.5f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, -15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 15f, 0f)
                close()
                moveTo(18f, 22.75f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
            }
        }.build()
        return _PaintBrushSubtract32!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrushSubtract32: ImageVector? = null
