package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TabDesktopCopy20: ImageVector
    get() {
        if (_TabDesktopCopy20 != null) {
            return _TabDesktopCopy20!!
        }
        _TabDesktopCopy20 = ImageVector.Builder(
            name = "TabDesktopCopy20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 2f)
                horizontalLineTo(9f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(18f)
                verticalLineToRelative(6.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-8f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5f, 12.5f)
                verticalLineToRelative(-8f)
                close()
                moveToRelative(5f, 0f)
                verticalLineTo(2f)
                horizontalLineToRelative(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 4.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(12.5f, 18f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.45f, -2f)
                horizontalLineTo(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 4f, 12.5f)
                verticalLineTo(5.05f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 7.5f)
                verticalLineTo(14f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(6.5f)
                close()
            }
        }.build()
        return _TabDesktopCopy20!!
    }

@Suppress("ObjectPropertyName")
private var _TabDesktopCopy20: ImageVector? = null
