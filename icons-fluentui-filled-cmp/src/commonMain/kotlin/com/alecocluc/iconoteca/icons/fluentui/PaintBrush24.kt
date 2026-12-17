package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PaintBrush24: ImageVector
    get() {
        if (_PaintBrush24 != null) {
            return _PaintBrush24!!
        }
        _PaintBrush24 = ImageVector.Builder(
            name = "PaintBrush24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 2f)
                verticalLineToRelative(3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(2f)
                horizontalLineToRelative(1.75f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(11f)
                horizontalLineTo(5f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(6.75f)
                close()
                moveTo(5f, 12.5f)
                verticalLineToRelative(1.75f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineTo(10f)
                verticalLineTo(20f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                verticalLineToRelative(-3.5f)
                horizontalLineToRelative(2.75f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(12.5f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _PaintBrush24!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrush24: ImageVector? = null
