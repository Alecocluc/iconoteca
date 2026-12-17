package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TabDesktopArrowClockwise16: ImageVector
    get() {
        if (_TabDesktopArrowClockwise16 != null) {
            return _TabDesktopArrowClockwise16!!
        }
        _TabDesktopArrowClockwise16 = ImageVector.Builder(
            name = "TabDesktopArrowClockwise16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(1.75f)
                curveTo(7f, 4.44f, 7.56f, 5f, 8.25f, 5f)
                horizontalLineTo(14f)
                verticalLineToRelative(7f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(9f)
                arcToRelative(4.98f, 4.98f, 0f, false, false, 0.25f, -5.64f)
                verticalLineTo(7.25f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.63f, -0.98f)
                arcTo(5f, 5f, 0f, false, false, 2f, 7f)
                verticalLineTo(4f)
                close()
                moveToRelative(6f, -2f)
                verticalLineToRelative(1.75f)
                curveToRelative(0f, 0.14f, 0.11f, 0.25f, 0.25f, 0.25f)
                horizontalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(8f)
                close()
                moveToRelative(0.25f, 5.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0.05f)
                verticalLineToRelative(0.44f)
                arcTo(4f, 4f, 0f, true, false, 9f, 11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0.01f)
                arcToRelative(3f, 3f, 0f, true, true, -1.34f, -2.5f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(7.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.05f)
                close()
            }
        }.build()
        return _TabDesktopArrowClockwise16!!
    }

@Suppress("ObjectPropertyName")
private var _TabDesktopArrowClockwise16: ImageVector? = null
