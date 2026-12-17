package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TabDesktopArrowLeft20: ImageVector
    get() {
        if (_TabDesktopArrowLeft20 != null) {
            return _TabDesktopArrowLeft20!!
        }
        _TabDesktopArrowLeft20 = ImageVector.Builder(
            name = "TabDesktopArrowLeft20",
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
                verticalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-4.1f)
                curveToRelative(0.16f, -0.32f, 0.3f, -0.65f, 0.4f, -1f)
                horizontalLineToRelative(3.7f)
                curveToRelative(0.82f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(7f)
                horizontalLineTo(9.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8f, 5.5f)
                verticalLineTo(4f)
                horizontalLineTo(5.5f)
                curveTo(4.67f, 4f, 4f, 4.67f, 4f, 5.5f)
                verticalLineToRelative(3.7f)
                curveToRelative(-0.35f, 0.1f, -0.69f, 0.24f, -1f, 0.4f)
                verticalLineTo(5.5f)
                close()
                moveTo(16f, 6f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, -0.68f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(9f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(16f)
                close()
                moveToRelative(-6f, 8.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-6.85f, -0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, 0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.15f, 0.35f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(4.71f, 15f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(4.7f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2f, 2f)
                close()
            }
        }.build()
        return _TabDesktopArrowLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _TabDesktopArrowLeft20: ImageVector? = null
