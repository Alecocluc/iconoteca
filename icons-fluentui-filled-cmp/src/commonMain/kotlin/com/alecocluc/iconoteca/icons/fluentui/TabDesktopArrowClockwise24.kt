package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TabDesktopArrowClockwise24: ImageVector
    get() {
        if (_TabDesktopArrowClockwise24 != null) {
            return _TabDesktopArrowClockwise24!!
        }
        _TabDesktopArrowClockwise24 = ImageVector.Builder(
            name = "TabDesktopArrowClockwise24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 3f)
                arcTo(2.75f, 2.75f, 0f, false, false, 3f, 5.75f)
                verticalLineToRelative(5.35f)
                arcToRelative(6.98f, 6.98f, 0f, false, true, 7.77f, -1.53f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 3.23f, 0.93f)
                verticalLineToRelative(1.9f)
                arcToRelative(6.97f, 6.97f, 0f, false, true, -1.1f, 8.6f)
                horizontalLineToRelative(5.35f)
                arcTo(2.75f, 2.75f, 0f, false, false, 21f, 18.25f)
                verticalLineTo(8f)
                horizontalLineToRelative(-7.75f)
                curveTo(12.01f, 8f, 11f, 7f, 11f, 5.75f)
                verticalLineTo(3f)
                horizontalLineTo(5.75f)
                close()
                moveToRelative(6.75f, 0f)
                verticalLineToRelative(2.75f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(21f)
                verticalLineToRelative(-0.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 18.25f, 3f)
                horizontalLineTo(12.5f)
                close()
                moveToRelative(0.5f, 10.25f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(1.33f)
                lineToRelative(-0.02f, -0.01f)
                arcTo(4.5f, 4.5f, 0f, true, false, 12.5f, 16f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                arcToRelative(6f, 6f, 0f, true, true, -2.5f, -4.87f)
                verticalLineToRelative(-0.63f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.75f, -0.75f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.75f)
                close()
            }
        }.build()
        return _TabDesktopArrowClockwise24!!
    }

@Suppress("ObjectPropertyName")
private var _TabDesktopArrowClockwise24: ImageVector? = null
