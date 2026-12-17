package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DrawerPlay20: ImageVector
    get() {
        if (_DrawerPlay20 != null) {
            return _DrawerPlay20!!
        }
        _DrawerPlay20 = ImageVector.Builder(
            name = "DrawerPlay20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.2f, 4f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(9.74f)
                curveToRelative(-0.3f, 0.26f, -0.64f, 0.48f, -1f, 0.66f)
                verticalLineToRelative(0.6f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(4f)
                verticalLineTo(8f)
                horizontalLineToRelative(4.6f)
                curveToRelative(-0.16f, -0.32f, -0.3f, -0.65f, -0.4f, -1f)
                horizontalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(2.02f)
                curveToRelative(0.03f, -0.34f, 0.1f, -0.68f, 0.19f, -1f)
                close()
                moveToRelative(5.3f, 6f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(-0.76f, -6.59f)
                lineToRelative(2.97f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.88f)
                lineToRelative(-2.97f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.74f, -0.44f)
                verticalLineToRelative(-3.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.74f, -0.44f)
                close()
            }
        }.build()
        return _DrawerPlay20!!
    }

@Suppress("ObjectPropertyName")
private var _DrawerPlay20: ImageVector? = null
