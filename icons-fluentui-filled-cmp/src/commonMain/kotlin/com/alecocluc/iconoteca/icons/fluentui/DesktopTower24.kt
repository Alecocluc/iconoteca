package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DesktopTower24: ImageVector
    get() {
        if (_DesktopTower24 != null) {
            return _DesktopTower24!!
        }
        _DesktopTower24 = ImageVector.Builder(
            name = "DesktopTower24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.25f)
                curveTo(2f, 3.01f, 3f, 2f, 4.25f, 2f)
                horizontalLineToRelative(5.5f)
                curveTo(10.99f, 2f, 12f, 3f, 12f, 4.25f)
                verticalLineTo(6f)
                horizontalLineTo(9.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 6f, 9.25f)
                verticalLineToRelative(6.5f)
                curveTo(6f, 17.55f, 7.46f, 19f, 9.25f, 19f)
                horizontalLineToRelative(1.25f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(-0.25f)
                arcTo(1.75f, 1.75f, 0f, false, false, 8.67f, 22f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 22f, 2f, 21f, 2f, 19.75f)
                verticalLineTo(4.25f)
                close()
                moveTo(9.25f, 7f)
                curveTo(8.01f, 7f, 7f, 8f, 7f, 9.25f)
                verticalLineToRelative(6.5f)
                curveTo(7f, 16.99f, 8f, 18f, 9.25f, 18f)
                horizontalLineToRelative(2.25f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(-1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(17.5f)
                verticalLineTo(18f)
                horizontalLineToRelative(2.25f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-6.5f)
                curveTo(22f, 8.01f, 21f, 7f, 19.75f, 7f)
                horizontalLineTo(9.25f)
                close()
                moveTo(16f, 18f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(-3f)
                verticalLineTo(18f)
                horizontalLineToRelative(3f)
                close()
            }
        }.build()
        return _DesktopTower24!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopTower24: ImageVector? = null
