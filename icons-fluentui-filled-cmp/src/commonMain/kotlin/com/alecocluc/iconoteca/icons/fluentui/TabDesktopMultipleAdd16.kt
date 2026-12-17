package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TabDesktopMultipleAdd16: ImageVector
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
                moveTo(5.5f, 1f)
                horizontalLineTo(6f)
                verticalLineToRelative(1.5f)
                curveTo(6f, 3.33f, 6.67f, 4f, 7.5f, 4f)
                horizontalLineTo(13f)
                verticalLineToRelative(4.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.02f, 2.45f)
                lineToRelative(0.02f, -0.45f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -8f, -4.9f)
                verticalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 1f)
                close()
                moveToRelative(5.3f, 11f)
                curveToRelative(-0.1f, 0.35f, -0.24f, 0.68f, -0.4f, 1f)
                horizontalLineToRelative(0.6f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.82f, -0.4f, -1.54f, -1f, -2f)
                verticalLineTo(9.01f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineToRelative(-0.2f)
                close()
                moveToRelative(-0.3f, -11f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.45f, 2f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(1f)
                horizontalLineToRelative(3.5f)
                close()
                moveToRelative(-0.5f, 9.5f)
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
