package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TabDesktopLink20: ImageVector
    get() {
        if (_TabDesktopLink20 != null) {
            return _TabDesktopLink20!!
        }
        _TabDesktopLink20 = ImageVector.Builder(
            name = "TabDesktopLink20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineToRelative(7.53f)
                arcToRelative(3.53f, 3.53f, 0f, false, false, -0.5f, -0.03f)
                horizontalLineTo(16f)
                verticalLineTo(7f)
                horizontalLineTo(9.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8f, 5.5f)
                verticalLineTo(4f)
                horizontalLineTo(5.5f)
                curveTo(4.67f, 4f, 4f, 4.67f, 4f, 5.5f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(3.54f)
                arcToRelative(3.53f, 3.53f, 0f, false, false, 0f, 1f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-9f)
                close()
                moveTo(16f, 6f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, -0.68f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(9f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(16f)
                close()
                moveToRelative(-3.5f, 8f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.5f)
                close()
                moveToRelative(3.5f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineTo(16f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                horizontalLineTo(16f)
                close()
                moveToRelative(-4f, 2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _TabDesktopLink20!!
    }

@Suppress("ObjectPropertyName")
private var _TabDesktopLink20: ImageVector? = null
