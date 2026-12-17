package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TabDesktopMultipleBottom24: ImageVector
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
                horizontalLineToRelative(1.52f)
                curveToRelative(0.12f, -0.85f, 0.85f, -1.5f, 1.73f, -1.5f)
                horizontalLineToRelative(8f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.88f, -0.65f, 1.61f, -1.5f, 1.73f)
                verticalLineTo(18f)
                curveToRelative(1.68f, -0.13f, 3f, -1.53f, 3f, -3.24f)
                verticalLineToRelative(-8f)
                arcTo(4.75f, 4.75f, 0f, false, false, 17.25f, 2f)
                horizontalLineToRelative(-8f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -3.24f, 3f)
                close()
                moveTo(2f, 9.25f)
                curveTo(2f, 7.45f, 3.46f, 6f, 5.25f, 6f)
                horizontalLineToRelative(9.5f)
                curveTo(16.55f, 6f, 18f, 7.46f, 18f, 9.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 1.8f, -1.45f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-9.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 18.75f)
                verticalLineToRelative(-9.5f)
                close()
                moveTo(5.25f, 7.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(7.25f)
                horizontalLineToRelative(5.75f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(1.75f)
                horizontalLineToRelative(3.25f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-9.5f)
                close()
                moveToRelative(4.75f, 13f)
                verticalLineToRelative(-1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(3.5f)
                verticalLineToRelative(0.75f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineTo(10f)
                close()
            }
        }.build()
        return _TabDesktopMultipleBottom24!!
    }

@Suppress("ObjectPropertyName")
private var _TabDesktopMultipleBottom24: ImageVector? = null
