package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutColumnTwoSplitLeft16: ImageVector
    get() {
        if (_LayoutColumnTwoSplitLeft16 != null) {
            return _LayoutColumnTwoSplitLeft16!!
        }
        _LayoutColumnTwoSplitLeft16 = ImageVector.Builder(
            name = "LayoutColumnTwoSplitLeft16",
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
                verticalLineTo(2f)
                horizontalLineToRelative(3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                close()
                moveToRelative(-7f, -12f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(5.5f)
                horizontalLineTo(2f)
                verticalLineToRelative(-3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                close()
                moveTo(2f, 8.5f)
                verticalLineToRelative(3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(3f)
                verticalLineTo(8.5f)
                horizontalLineTo(2f)
                close()
            }
        }.build()
        return _LayoutColumnTwoSplitLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnTwoSplitLeft16: ImageVector? = null
