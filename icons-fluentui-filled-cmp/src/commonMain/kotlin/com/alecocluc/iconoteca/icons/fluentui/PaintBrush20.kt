package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PaintBrush20: ImageVector
    get() {
        if (_PaintBrush20 != null) {
            return _PaintBrush20!!
        }
        _PaintBrush20 = ImageVector.Builder(
            name = "PaintBrush20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 4.5f)
                verticalLineTo(2f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(10f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(13f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(2f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                close()
                moveToRelative(5f, 5.5f)
                horizontalLineTo(5f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(3.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                verticalLineTo(13f)
                horizontalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-1f)
                close()
            }
        }.build()
        return _PaintBrush20!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrush20: ImageVector? = null
