package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TabDesktopBottom28: ImageVector
    get() {
        if (_TabDesktopBottom28 != null) {
            return _TabDesktopBottom28!!
        }
        _TabDesktopBottom28 = ImageVector.Builder(
            name = "TabDesktopBottom28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.25f, 20f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineTo(25f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                verticalLineTo(20f)
                horizontalLineToRelative(11.25f)
                close()
                moveToRelative(7f, -17f)
                arcTo(3.75f, 3.75f, 0f, false, true, 25f, 6.75f)
                verticalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21.25f, 25f)
                horizontalLineTo(17f)
                verticalLineToRelative(-3.75f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -2.75f, -2.75f)
                horizontalLineTo(3f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                horizontalLineToRelative(14.5f)
                close()
            }
        }.build()
        return _TabDesktopBottom28!!
    }

@Suppress("ObjectPropertyName")
private var _TabDesktopBottom28: ImageVector? = null
