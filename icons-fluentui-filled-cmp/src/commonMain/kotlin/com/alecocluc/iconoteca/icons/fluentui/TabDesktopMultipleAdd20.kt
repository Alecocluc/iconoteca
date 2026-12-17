package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TabDesktopMultipleAdd20: ImageVector
    get() {
        if (_TabDesktopMultipleAdd20 != null) {
            return _TabDesktopMultipleAdd20!!
        }
        _TabDesktopMultipleAdd20 = ImageVector.Builder(
            name = "TabDesktopMultipleAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineTo(6f)
                verticalLineToRelative(2.5f)
                curveTo(6f, 5.33f, 6.67f, 6f, 7.5f, 6f)
                horizontalLineTo(15f)
                verticalLineToRelative(6.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-1.52f)
                lineToRelative(0.02f, -0.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -9f, -4.24f)
                verticalLineTo(4.5f)
                close()
                moveTo(10.8f, 16f)
                arcToRelative(5.49f, 5.49f, 0f, false, true, -1.06f, 2f)
                horizontalLineTo(14f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(7.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2f, -2.45f)
                verticalLineToRelative(7.45f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-1.7f)
                close()
                moveTo(7f, 4.5f)
                verticalLineTo(2f)
                horizontalLineToRelative(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 4.5f)
                verticalLineTo(5f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(3f, 10f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(14f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(5f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _TabDesktopMultipleAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _TabDesktopMultipleAdd20: ImageVector? = null
