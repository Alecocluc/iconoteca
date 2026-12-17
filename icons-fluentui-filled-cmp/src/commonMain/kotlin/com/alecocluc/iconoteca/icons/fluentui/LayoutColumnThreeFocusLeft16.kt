package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutColumnThreeFocusLeft16: ImageVector
    get() {
        if (_LayoutColumnThreeFocusLeft16 != null) {
            return _LayoutColumnThreeFocusLeft16!!
        }
        _LayoutColumnThreeFocusLeft16 = ImageVector.Builder(
            name = "LayoutColumnThreeFocusLeft16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                close()
                moveTo(9f, 13f)
                verticalLineTo(3f)
                horizontalLineTo(6f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(1f, 0f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(10f)
                verticalLineToRelative(10f)
                close()
            }
        }.build()
        return _LayoutColumnThreeFocusLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnThreeFocusLeft16: ImageVector? = null
