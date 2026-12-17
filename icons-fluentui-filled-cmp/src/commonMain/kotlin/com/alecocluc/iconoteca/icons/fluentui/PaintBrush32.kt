package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PaintBrush32: ImageVector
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
                moveTo(17f, 7f)
                verticalLineTo(2f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(20f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                close()
                moveToRelative(9f, 9f)
                horizontalLineTo(6f)
                verticalLineToRelative(2.75f)
                curveTo(6f, 20.55f, 7.46f, 22f, 9.25f, 22f)
                horizontalLineTo(13f)
                verticalLineToRelative(5f)
                arcToRelative(3f, 3f, 0f, true, false, 6f, 0f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(3.75f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(16f)
                close()
            }
        }.build()
        return _PaintBrush32!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrush32: ImageVector? = null
