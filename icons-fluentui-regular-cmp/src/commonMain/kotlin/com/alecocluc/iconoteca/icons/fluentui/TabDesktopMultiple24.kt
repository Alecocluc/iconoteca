package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TabDesktopMultiple24: ImageVector
    get() {
        if (_TabDesktopMultiple24 != null) {
            return _TabDesktopMultiple24!!
        }
        _TabDesktopMultiple24 = ImageVector.Builder(
            name = "TabDesktopMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.25f, 22f)
                arcTo(3.25f, 3.25f, 0f, false, true, 6f, 19f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.13f, 0.85f, 0.86f, 1.5f, 1.74f, 1.5f)
                horizontalLineToRelative(8f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-8f)
                curveToRelative(0f, -0.88f, -0.65f, -1.61f, -1.5f, -1.73f)
                verticalLineTo(6f)
                curveToRelative(1.68f, 0.13f, 3f, 1.53f, 3f, 3.24f)
                verticalLineToRelative(8f)
                arcTo(4.75f, 4.75f, 0f, false, true, 17.25f, 22f)
                horizontalLineToRelative(-8f)
                close()
                moveTo(2f, 5.25f)
                curveTo(2f, 3.45f, 3.46f, 2f, 5.25f, 2f)
                horizontalLineToRelative(9.5f)
                curveTo(16.55f, 2f, 18f, 3.46f, 18f, 5.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-9.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 14.75f)
                verticalLineToRelative(-9.5f)
                close()
                moveTo(5.25f, 3.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(9.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(7.5f)
                horizontalLineToRelative(-5.75f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineTo(3.5f)
                horizontalLineTo(5.25f)
                close()
                moveToRelative(4.75f, 0f)
                verticalLineToRelative(1.75f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(5.75f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(10f)
                close()
            }
        }.build()
        return _TabDesktopMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _TabDesktopMultiple24: ImageVector? = null
