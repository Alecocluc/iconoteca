package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TabDesktopArrowClockwise20: ImageVector
    get() {
        if (_TabDesktopArrowClockwise20 != null) {
            return _TabDesktopArrowClockwise20!!
        }
        _TabDesktopArrowClockwise20 = ImageVector.Builder(
            name = "TabDesktopArrowClockwise20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineToRelative(3.76f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, 5.2f, -1f)
                arcTo(1.5f, 1.5f, 0f, false, true, 11f, 9f)
                verticalLineToRelative(1.34f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, -0.26f, 6.66f)
                horizontalLineToRelative(3.76f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(7f)
                horizontalLineTo(9.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8f, 5.5f)
                verticalLineTo(3f)
                horizontalLineTo(5.5f)
                close()
                moveTo(9f, 3f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(17f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineTo(9f)
                close()
                moveToRelative(1f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.8f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 1.7f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -2f, -3.74f)
                verticalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, -0.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _TabDesktopArrowClockwise20!!
    }

@Suppress("ObjectPropertyName")
private var _TabDesktopArrowClockwise20: ImageVector? = null
