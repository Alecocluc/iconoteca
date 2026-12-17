package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PaintBrush32: ImageVector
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
                moveTo(6f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(15.75f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(20f)
                verticalLineToRelative(4f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineTo(9.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 6f, 18.75f)
                verticalLineTo(3f)
                close()
                moveToRelative(2f, 1f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(16f)
                verticalLineTo(4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(4f)
                horizontalLineTo(8f)
                close()
                moveToRelative(16f, 14.75f)
                verticalLineTo(16f)
                horizontalLineTo(8f)
                verticalLineToRelative(2.75f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3.75f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                close()
            }
        }.build()
        return _PaintBrush32!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrush32: ImageVector? = null
