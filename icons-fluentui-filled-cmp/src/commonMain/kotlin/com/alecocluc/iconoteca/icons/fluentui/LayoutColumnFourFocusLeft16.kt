package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutColumnFourFocusLeft16: ImageVector
    get() {
        if (_LayoutColumnFourFocusLeft16 != null) {
            return _LayoutColumnFourFocusLeft16!!
        }
        _LayoutColumnFourFocusLeft16 = ImageVector.Builder(
            name = "LayoutColumnFourFocusLeft16",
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
                moveTo(5f, 13f)
                verticalLineTo(3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(10f)
                horizontalLineTo(5f)
                close()
                moveToRelative(3f, 0f)
                verticalLineTo(3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(10f)
                horizontalLineTo(8f)
                close()
                moveToRelative(3f, 0f)
                verticalLineTo(3f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(11f)
                close()
            }
        }.build()
        return _LayoutColumnFourFocusLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnFourFocusLeft16: ImageVector? = null
