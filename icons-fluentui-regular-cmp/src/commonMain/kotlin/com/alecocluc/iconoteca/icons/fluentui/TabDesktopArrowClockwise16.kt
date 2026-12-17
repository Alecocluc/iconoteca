package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TabDesktopArrowClockwise16: ImageVector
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
                moveTo(4f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(3f)
                arcToRelative(5f, 5f, 0f, false, true, 1f, -0.58f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(0.75f)
                curveTo(7f, 4.44f, 7.56f, 5f, 8.25f, 5f)
                horizontalLineTo(13f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(9.58f)
                arcTo(5f, 5f, 0f, false, true, 9f, 14f)
                horizontalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(9f, 2f)
                horizontalLineTo(8.25f)
                arcTo(0.25f, 0.25f, 0f, false, true, 8f, 3.75f)
                verticalLineTo(3f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                close()
                moveTo(7.75f, 6.75f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.66f)
                arcTo(3f, 3f, 0f, true, false, 8f, 11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                arcToRelative(4f, 4f, 0f, true, true, -1.75f, -3.3f)
                verticalLineToRelative(-0.45f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _TabDesktopArrowClockwise16!!
    }

@Suppress("ObjectPropertyName")
private var _TabDesktopArrowClockwise16: ImageVector? = null
