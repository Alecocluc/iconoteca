package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TabDesktopArrowClockwise24: ImageVector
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
                curveToRelative(0.44f, -0.45f, 0.95f, -0.84f, 1.5f, -1.16f)
                verticalLineTo(5.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineTo(11f)
                verticalLineToRelative(1.25f)
                curveTo(11f, 6.99f, 12f, 8f, 13.25f, 8f)
                horizontalLineToRelative(6.25f)
                verticalLineToRelative(10.25f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-4.19f)
                arcTo(7.03f, 7.03f, 0f, false, true, 12.9f, 21f)
                horizontalLineToRelative(5.35f)
                arcTo(2.75f, 2.75f, 0f, false, false, 21f, 18.25f)
                verticalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 18.25f, 3f)
                horizontalLineTo(5.75f)
                close()
                moveTo(19.5f, 6.5f)
                horizontalLineToRelative(-6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(4.5f)
                horizontalLineToRelative(5.75f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(0.75f)
                close()
                moveToRelative(-7.25f, 3.25f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.75f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(1.33f)
                lineToRelative(-0.02f, -0.01f)
                arcTo(4.5f, 4.5f, 0f, true, false, 12.5f, 16f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                arcToRelative(6f, 6f, 0f, true, true, -2.5f, -4.87f)
                verticalLineToRelative(-0.63f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _TabDesktopArrowClockwise24!!
    }

@Suppress("ObjectPropertyName")
private var _TabDesktopArrowClockwise24: ImageVector? = null
