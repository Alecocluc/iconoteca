package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutCellFourFocusTopLeft16: ImageVector
    get() {
        if (_LayoutCellFourFocusTopLeft16 != null) {
            return _LayoutCellFourFocusTopLeft16!!
        }
        _LayoutCellFourFocusTopLeft16 = ImageVector.Builder(
            name = "LayoutCellFourFocusTopLeft16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(3f, 8.5f)
                horizontalLineToRelative(4.5f)
                verticalLineTo(13f)
                horizontalLineToRelative(-3f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 11.5f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(10f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-3f)
                verticalLineTo(8.5f)
                horizontalLineTo(13f)
                close()
                moveToRelative(-4.5f, -1f)
                verticalLineTo(3f)
                horizontalLineToRelative(3f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(3f)
                horizontalLineTo(8.5f)
                close()
            }
        }.build()
        return _LayoutCellFourFocusTopLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutCellFourFocusTopLeft16: ImageVector? = null
