package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TabDesktopMultiple16: ImageVector
    get() {
        if (_TabDesktopMultiple16 != null) {
            return _TabDesktopMultiple16!!
        }
        _TabDesktopMultiple16 = ImageVector.Builder(
            name = "TabDesktopMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                horizontalLineTo(5f)
                verticalLineToRelative(1.5f)
                curveTo(5f, 4.33f, 5.67f, 5f, 6.5f, 5f)
                horizontalLineTo(12f)
                verticalLineToRelative(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9.5f, 12f)
                horizontalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 9.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                close()
                moveToRelative(5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.45f, 2f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(2f)
                horizontalLineToRelative(3.5f)
                close()
                moveToRelative(-5f, 11f)
                curveToRelative(0.45f, 0.6f, 1.18f, 1f, 2f, 1f)
                horizontalLineTo(10f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(6.5f)
                curveToRelative(0f, -0.82f, -0.4f, -1.54f, -1f, -2f)
                verticalLineTo(10.01f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                lineTo(4.5f, 13f)
                close()
            }
        }.build()
        return _TabDesktopMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _TabDesktopMultiple16: ImageVector? = null
