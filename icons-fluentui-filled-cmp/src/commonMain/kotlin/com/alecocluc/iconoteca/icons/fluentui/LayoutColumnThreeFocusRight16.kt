package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutColumnThreeFocusRight16: ImageVector
    get() {
        if (_LayoutColumnThreeFocusRight16 != null) {
            return _LayoutColumnThreeFocusRight16!!
        }
        _LayoutColumnThreeFocusRight16 = ImageVector.Builder(
            name = "LayoutColumnThreeFocusRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-7f)
                close()
                moveTo(7f, 13f)
                verticalLineTo(3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(10f)
                horizontalLineTo(7f)
                close()
                moveToRelative(-1f, 0f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 11.5f)
                verticalLineToRelative(-7f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineTo(6f)
                verticalLineToRelative(10f)
                close()
            }
        }.build()
        return _LayoutColumnThreeFocusRight16!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnThreeFocusRight16: ImageVector? = null
