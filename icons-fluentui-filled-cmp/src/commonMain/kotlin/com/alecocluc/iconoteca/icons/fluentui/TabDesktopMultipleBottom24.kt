package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TabDesktopMultipleBottom24: ImageVector
    get() {
        if (_TabDesktopMultipleBottom24 != null) {
            return _TabDesktopMultipleBottom24!!
        }
        _TabDesktopMultipleBottom24 = ImageVector.Builder(
            name = "TabDesktopMultipleBottom24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 5f)
                curveToRelative(0.14f, -1.68f, 1.54f, -3f, 3.25f, -3f)
                horizontalLineToRelative(8f)
                arcTo(4.75f, 4.75f, 0f, false, true, 22f, 6.75f)
                verticalLineToRelative(8f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3f, 3.24f)
                verticalLineTo(9.25f)
                curveTo(19f, 6.9f, 17.1f, 5f, 14.75f, 5f)
                horizontalLineTo(6f)
                close()
                moveToRelative(-0.75f, 1f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 9.25f)
                verticalLineToRelative(7.25f)
                horizontalLineToRelative(7.25f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineTo(22f)
                horizontalLineToRelative(3.25f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-9.5f)
                curveTo(18f, 7.45f, 16.55f, 6f, 14.75f, 6f)
                horizontalLineToRelative(-9.5f)
                close()
                moveTo(2f, 18.75f)
                verticalLineTo(18f)
                horizontalLineToRelative(7.25f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(22f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 18.75f)
                close()
            }
        }.build()
        return _TabDesktopMultipleBottom24!!
    }

@Suppress("ObjectPropertyName")
private var _TabDesktopMultipleBottom24: ImageVector? = null
