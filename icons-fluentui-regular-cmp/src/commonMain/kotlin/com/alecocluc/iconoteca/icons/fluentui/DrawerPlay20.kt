package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DrawerPlay20: ImageVector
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
                moveTo(17f, 9.74f)
                verticalLineTo(15f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(2.2f)
                curveToRelative(-0.08f, 0.32f, -0.15f, 0.66f, -0.18f, 1f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                horizontalLineToRelative(4.2f)
                curveToRelative(0.1f, 0.35f, 0.24f, 0.68f, 0.4f, 1f)
                horizontalLineTo(4f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(16f)
                verticalLineToRelative(-0.6f)
                curveToRelative(0.36f, -0.18f, 0.7f, -0.4f, 1f, -0.66f)
                close()
                moveTo(14f, 17f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-3.04f)
                arcToRelative(3f, 3f, 0f, false, true, -5.92f, 0f)
                horizontalLineTo(4f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(-0.5f, -7f)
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
