package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TabDesktopMultipleBottom20: ImageVector
    get() {
        if (_TabDesktopMultipleBottom20 != null) {
            return _TabDesktopMultipleBottom20!!
        }
        _TabDesktopMultipleBottom20 = ImageVector.Builder(
            name = "TabDesktopMultipleBottom20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.05f, 4f)
                horizontalLineToRelative(7.45f)
                arcTo(3.5f, 3.5f, 0f, false, true, 16f, 7.5f)
                verticalLineToRelative(7.45f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2f, -2.45f)
                verticalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(7.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.45f, 2f)
                close()
                moveTo(2f, 7.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 5f)
                horizontalLineToRelative(8f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 7.5f)
                verticalLineToRelative(8f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(11f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(2f)
                verticalLineTo(7.5f)
                close()
                moveToRelative(8f, 8f)
                verticalLineTo(18f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 15.5f)
                verticalLineTo(15f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                close()
            }
        }.build()
        return _TabDesktopMultipleBottom20!!
    }

@Suppress("ObjectPropertyName")
private var _TabDesktopMultipleBottom20: ImageVector? = null
