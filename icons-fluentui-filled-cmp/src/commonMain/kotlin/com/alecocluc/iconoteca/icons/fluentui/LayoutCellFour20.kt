package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutCellFour20: ImageVector
    get() {
        if (_LayoutCellFour20 != null) {
            return _LayoutCellFour20!!
        }
        _LayoutCellFour20 = ImageVector.Builder(
            name = "LayoutCellFour20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 17f)
                horizontalLineToRelative(-3.5f)
                verticalLineToRelative(-6.5f)
                horizontalLineTo(17f)
                verticalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                close()
                moveToRelative(3f, -7.5f)
                horizontalLineToRelative(-6.5f)
                verticalLineTo(3f)
                horizontalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(3.5f)
                close()
                moveToRelative(-7.5f, 0f)
                verticalLineTo(3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(6.5f)
                close()
                moveToRelative(-6.5f, 1f)
                verticalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(3.5f)
                verticalLineToRelative(-6.5f)
                horizontalLineTo(3f)
                close()
            }
        }.build()
        return _LayoutCellFour20!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutCellFour20: ImageVector? = null
