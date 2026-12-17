package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutRowTwoSplitBottom16: ImageVector
    get() {
        if (_LayoutRowTwoSplitBottom16 != null) {
            return _LayoutRowTwoSplitBottom16!!
        }
        _LayoutRowTwoSplitBottom16 = ImageVector.Builder(
            name = "LayoutRowTwoSplitBottom16",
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
                verticalLineToRelative(3f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(14f, 8.5f)
                horizontalLineTo(8.5f)
                verticalLineTo(14f)
                horizontalLineToRelative(3f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(-6.5f, 0f)
                horizontalLineTo(2f)
                verticalLineToRelative(3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(3f)
                verticalLineTo(8.5f)
                close()
            }
        }.build()
        return _LayoutRowTwoSplitBottom16!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutRowTwoSplitBottom16: ImageVector? = null
