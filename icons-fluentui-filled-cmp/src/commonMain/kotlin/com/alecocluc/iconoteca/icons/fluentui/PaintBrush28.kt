package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PaintBrush28: ImageVector
    get() {
        if (_PaintBrush28 != null) {
            return _PaintBrush28!!
        }
        _PaintBrush28 = ImageVector.Builder(
            name = "PaintBrush28",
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
                moveTo(6f, 14.5f)
                verticalLineToRelative(1.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 8.75f, 19f)
                horizontalLineToRelative(2.75f)
                verticalLineToRelative(4.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                verticalLineTo(19f)
                horizontalLineToRelative(2.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 22f, 16.25f)
                verticalLineTo(14.5f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _PaintBrush28!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrush28: ImageVector? = null
