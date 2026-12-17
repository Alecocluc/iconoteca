package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DesktopTower24: ImageVector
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
                moveTo(4.25f, 2f)
                curveTo(3.01f, 2f, 2f, 3f, 2f, 4.25f)
                verticalLineToRelative(15.5f)
                curveTo(2f, 20.99f, 3f, 22f, 4.25f, 22f)
                horizontalLineToRelative(4.42f)
                arcToRelative(1.74f, 1.74f, 0f, false, true, 0f, -1.5f)
                horizontalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(4.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(6f)
                horizontalLineTo(12f)
                verticalLineTo(4.25f)
                curveTo(12f, 3.01f, 11f, 2f, 9.75f, 2f)
                horizontalLineToRelative(-5.5f)
                close()
                moveTo(7f, 9.25f)
                curveTo(7f, 8.01f, 8f, 7f, 9.25f, 7f)
                horizontalLineToRelative(10.5f)
                curveTo(20.99f, 7f, 22f, 8f, 22f, 9.25f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(17.5f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(1.25f)
                verticalLineTo(18f)
                horizontalLineTo(9.25f)
                curveTo(8.01f, 18f, 7f, 17f, 7f, 15.75f)
                verticalLineToRelative(-6.5f)
                close()
                moveToRelative(9f, 11.25f)
                verticalLineTo(18f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(3.75f, -4f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(9.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(10.5f)
                close()
            }
        }.build()
        return _DesktopTower24!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopTower24: ImageVector? = null
