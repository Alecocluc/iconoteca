package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutCellFour24: ImageVector
    get() {
        if (_LayoutCellFour24 != null) {
            return _LayoutCellFour24!!
        }
        _LayoutCellFour24 = ImageVector.Builder(
            name = "LayoutCellFour24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 21f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-8.25f)
                horizontalLineTo(21f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                close()
                moveTo(21f, 11.25f)
                horizontalLineToRelative(-8.25f)
                verticalLineTo(3f)
                horizontalLineToRelative(5f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(-9.75f, 0f)
                verticalLineTo(3f)
                horizontalLineToRelative(-5f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(8.25f)
                close()
                moveTo(3f, 12.75f)
                verticalLineToRelative(5f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-8.25f)
                horizontalLineTo(3f)
                close()
            }
        }.build()
        return _LayoutCellFour24!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutCellFour24: ImageVector? = null
