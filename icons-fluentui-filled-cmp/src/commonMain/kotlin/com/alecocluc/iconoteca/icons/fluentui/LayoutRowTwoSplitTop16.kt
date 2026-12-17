package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutRowTwoSplitTop16: ImageVector
    get() {
        if (_LayoutRowTwoSplitTop16 != null) {
            return _LayoutRowTwoSplitTop16!!
        }
        _LayoutRowTwoSplitTop16 = ImageVector.Builder(
            name = "LayoutRowTwoSplitTop16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 7.5f)
                verticalLineTo(2f)
                horizontalLineToRelative(-3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(5.5f)
                close()
                moveToRelative(1f, 0f)
                horizontalLineTo(14f)
                verticalLineToRelative(-3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(5.5f)
                close()
                moveToRelative(5.5f, 1f)
                horizontalLineTo(2f)
                verticalLineToRelative(3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _LayoutRowTwoSplitTop16!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutRowTwoSplitTop16: ImageVector? = null
