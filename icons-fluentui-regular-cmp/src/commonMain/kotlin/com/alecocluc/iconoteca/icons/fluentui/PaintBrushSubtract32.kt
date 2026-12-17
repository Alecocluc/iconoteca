package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PaintBrushSubtract32: ImageVector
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
                moveTo(7f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(15.75f)
                curveTo(6f, 20.55f, 7.46f, 22f, 9.25f, 22f)
                horizontalLineTo(12f)
                verticalLineToRelative(4f)
                arcToRelative(4f, 4f, 0f, false, false, 5.14f, 3.83f)
                arcToRelative(9.05f, 9.05f, 0f, false, true, -1.67f, -1.9f)
                arcTo(2f, 2f, 0f, false, true, 14f, 26f)
                verticalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(9.25f)
                curveTo(8.56f, 20f, 8f, 19.44f, 8f, 18.75f)
                verticalLineTo(16f)
                horizontalLineToRelative(9.34f)
                arcTo(8.96f, 8.96f, 0f, false, true, 23f, 14f)
                horizontalLineTo(8f)
                verticalLineTo(4f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(10.05f)
                curveToRelative(0.7f, 0.08f, 1.36f, 0.24f, 2f, 0.46f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(7f)
                close()
                moveToRelative(23.5f, 21f)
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
