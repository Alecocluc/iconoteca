package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutColumnTwoSplitRight16: ImageVector
    get() {
        if (_LayoutColumnTwoSplitRight16 != null) {
            return _LayoutColumnTwoSplitRight16!!
        }
        _LayoutColumnTwoSplitRight16 = ImageVector.Builder(
            name = "LayoutColumnTwoSplitRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 14f)
                horizontalLineToRelative(-3f)
                verticalLineTo(8.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(3f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                close()
                moveTo(14f, 7.5f)
                horizontalLineTo(8.5f)
                verticalLineTo(2f)
                horizontalLineToRelative(3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(3f)
                close()
                moveTo(4.5f, 2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(-3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                close()
            }
        }.build()
        return _LayoutColumnTwoSplitRight16!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnTwoSplitRight16: ImageVector? = null
