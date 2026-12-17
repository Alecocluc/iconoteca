package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TabDesktopMultipleAdd16: ImageVector
    get() {
        if (_TabDesktopMultipleAdd16 != null) {
            return _TabDesktopMultipleAdd16!!
        }
        _TabDesktopMultipleAdd16 = ImageVector.Builder(
            name = "TabDesktopMultipleAdd16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 3.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 1f)
                horizontalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 13f, 3.5f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.02f, 2.45f)
                arcToRelative(5.58f, 5.58f, 0f, false, false, -0.01f, -1.03f)
                arcTo(1.5f, 1.5f, 0f, false, false, 12f, 8.5f)
                verticalLineTo(4f)
                horizontalLineTo(7.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6f, 2.5f)
                verticalLineTo(2f)
                horizontalLineToRelative(-0.5f)
                curveTo(4.67f, 2f, 4f, 2.67f, 4f, 3.5f)
                verticalLineToRelative(1.7f)
                curveToRelative(-0.35f, 0.1f, -0.68f, 0.24f, -1f, 0.4f)
                verticalLineTo(3.5f)
                close()
                moveToRelative(7.8f, 8.5f)
                curveToRelative(-0.1f, 0.35f, -0.24f, 0.68f, -0.4f, 1f)
                horizontalLineToRelative(0.6f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.82f, -0.4f, -1.54f, -1f, -2f)
                verticalLineTo(9.01f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineToRelative(-0.2f)
                close()
                moveTo(7f, 2f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4.41f)
                curveToRelative(-0.2f, -0.58f, -0.76f, -1f, -1.41f, -1f)
                horizontalLineTo(7f)
                close()
                moveToRelative(3f, 8.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(10f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(5f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(11f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6f)
                verticalLineTo(8.5f)
                close()
            }
        }.build()
        return _TabDesktopMultipleAdd16!!
    }

@Suppress("ObjectPropertyName")
private var _TabDesktopMultipleAdd16: ImageVector? = null
