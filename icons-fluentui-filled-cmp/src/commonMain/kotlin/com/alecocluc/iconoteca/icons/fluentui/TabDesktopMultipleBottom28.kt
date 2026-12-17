package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TabDesktopMultipleBottom28: ImageVector
    get() {
        if (_TabDesktopMultipleBottom28 != null) {
            return _TabDesktopMultipleBottom28!!
        }
        _TabDesktopMultipleBottom28 = ImageVector.Builder(
            name = "TabDesktopMultipleBottom28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.75f, 21f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineTo(26f)
                horizontalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 22.25f)
                verticalLineTo(21f)
                horizontalLineToRelative(8.75f)
                close()
                moveToRelative(6.5f, -14f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21f, 10.75f)
                verticalLineToRelative(11.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 17.25f, 26f)
                horizontalLineTo(13.5f)
                verticalLineToRelative(-3.75f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -2.75f, -2.75f)
                horizontalLineTo(2f)
                verticalLineToRelative(-8.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.75f, 7f)
                horizontalLineToRelative(11.5f)
                close()
                moveToRelative(3f, -5f)
                arcTo(5.75f, 5.75f, 0f, false, true, 26f, 7.75f)
                verticalLineToRelative(9.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 22.25f, 21f)
                horizontalLineTo(22f)
                verticalLineTo(10.75f)
                arcTo(4.75f, 4.75f, 0f, false, false, 17.25f, 6f)
                horizontalLineTo(7f)
                verticalLineToRelative(-0.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 10.75f, 2f)
                horizontalLineToRelative(9.5f)
                close()
            }
        }.build()
        return _TabDesktopMultipleBottom28!!
    }

@Suppress("ObjectPropertyName")
private var _TabDesktopMultipleBottom28: ImageVector? = null
