package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TabDesktopSearch16: ImageVector
    get() {
        if (_TabDesktopSearch16 != null) {
            return _TabDesktopSearch16!!
        }
        _TabDesktopSearch16 = ImageVector.Builder(
            name = "TabDesktopSearch16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(1.5f)
                curveTo(7f, 4.33f, 7.67f, 5f, 8.5f, 5f)
                horizontalLineTo(14f)
                verticalLineToRelative(7f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-1.09f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.35f, -0.56f)
                lineToRelative(-2f, -2f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 5.76f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
                moveToRelative(8f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(2f)
                horizontalLineToRelative(4f)
                close()
                moveTo(4.5f, 13f)
                curveToRelative(0.79f, 0f, 1.51f, -0.26f, 2.1f, -0.7f)
                lineToRelative(2.55f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(7.3f, 11.6f)
                arcTo(3.5f, 3.5f, 0f, true, false, 4.5f, 13f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
            }
        }.build()
        return _TabDesktopSearch16!!
    }

@Suppress("ObjectPropertyName")
private var _TabDesktopSearch16: ImageVector? = null
