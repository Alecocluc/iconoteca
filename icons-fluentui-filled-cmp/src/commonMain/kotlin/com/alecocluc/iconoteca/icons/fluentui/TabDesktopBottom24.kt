package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TabDesktopBottom24: ImageVector
    get() {
        if (_TabDesktopBottom24 != null) {
            return _TabDesktopBottom24!!
        }
        _TabDesktopBottom24 = ImageVector.Builder(
            name = "TabDesktopBottom24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(14.5f)
                verticalLineToRelative(-3.25f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(3f)
                verticalLineTo(6.25f)
                close()
                moveTo(3f, 17f)
                verticalLineToRelative(0.75f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineTo(13f)
                verticalLineToRelative(-3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(3f)
                close()
            }
        }.build()
        return _TabDesktopBottom24!!
    }

@Suppress("ObjectPropertyName")
private var _TabDesktopBottom24: ImageVector? = null
