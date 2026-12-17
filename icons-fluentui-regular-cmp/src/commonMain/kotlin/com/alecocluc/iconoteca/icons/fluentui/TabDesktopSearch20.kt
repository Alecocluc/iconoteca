package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TabDesktopSearch20: ImageVector
    get() {
        if (_TabDesktopSearch20 != null) {
            return _TabDesktopSearch20!!
        }
        _TabDesktopSearch20 = ImageVector.Builder(
            name = "TabDesktopSearch20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineToRelative(3.26f)
                curveToRelative(0.3f, -0.2f, 0.64f, -0.38f, 1f, -0.5f)
                verticalLineTo(5.5f)
                curveTo(4f, 4.67f, 4.67f, 4f, 5.5f, 4f)
                horizontalLineTo(8f)
                verticalLineToRelative(1.5f)
                curveTo(8f, 6.33f, 8.67f, 7f, 9.5f, 7f)
                horizontalLineTo(16f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.83f, -0.68f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-3.38f)
                lineToRelative(0.44f, 0.44f)
                curveToRelative(0.16f, 0.16f, 0.28f, 0.36f, 0.35f, 0.56f)
                horizontalLineToRelative(2.59f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(16f, 5.5f)
                verticalLineTo(6f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(4f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.82f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
                moveTo(5.5f, 16f)
                curveToRelative(0.79f, 0f, 1.51f, -0.26f, 2.1f, -0.7f)
                lineToRelative(2.55f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(8.3f, 14.6f)
                arcTo(3.5f, 3.5f, 0f, true, false, 5.5f, 16f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
            }
        }.build()
        return _TabDesktopSearch20!!
    }

@Suppress("ObjectPropertyName")
private var _TabDesktopSearch20: ImageVector? = null
