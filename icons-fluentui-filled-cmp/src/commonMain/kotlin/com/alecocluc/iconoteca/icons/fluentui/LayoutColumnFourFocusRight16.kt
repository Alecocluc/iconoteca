package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutColumnFourFocusRight16: ImageVector
    get() {
        if (_LayoutColumnFourFocusRight16 != null) {
            return _LayoutColumnFourFocusRight16!!
        }
        _LayoutColumnFourFocusRight16 = ImageVector.Builder(
            name = "LayoutColumnFourFocusRight16",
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
                moveTo(3f, 4.5f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineTo(5f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(-0.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 11.5f)
                verticalLineToRelative(-7f)
                close()
                moveTo(6f, 13f)
                verticalLineTo(3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(10f)
                horizontalLineTo(6f)
                close()
                moveToRelative(5f, 0f)
                horizontalLineTo(9f)
                verticalLineTo(3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(10f)
                close()
            }
        }.build()
        return _LayoutColumnFourFocusRight16!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnFourFocusRight16: ImageVector? = null
